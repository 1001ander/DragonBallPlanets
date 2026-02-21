package edu.ucne.dragonballplanets.presentation.planets.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.dragonballplanets.domain.usecase.GetPlanetsUseCase
import edu.ucne.dragonballplanets.util.Resource
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlanetListViewModel @Inject constructor(
    private val getPlanetsUseCase: GetPlanetsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PlanetListUiState())
    val state = _state.asStateFlow()

    private var searchJob: Job? = null

    init {
        loadPlanets()
    }

    fun onEvent(event: PlanetListEvent) {
        when (event) {
            is PlanetListEvent.UpdateNameFilter -> {
                _state.update { it.copy(filterName = event.name) }


                searchJob?.cancel()


                searchJob = viewModelScope.launch {
                    delay(300)
                    loadPlanets()
                }
            }
            PlanetListEvent.Search -> loadPlanets()
            PlanetListEvent.LoadPlanets -> loadPlanets()
        }
    }

    private fun loadPlanets() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            val name = _state.value.filterName.takeIf { it.isNotBlank() }

            when (val result = getPlanetsUseCase(name = name)) {
                is Resource.Success -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            planets = result.data ?: emptyList(),
                            error = null
                        )
                    }
                }
                is Resource.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                }
                is Resource.Loading -> Unit
            }
        }
    }
}