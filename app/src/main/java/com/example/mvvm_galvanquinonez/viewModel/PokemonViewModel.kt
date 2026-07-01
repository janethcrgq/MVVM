package com.example.mvvm_galvanquinonez.viewModel

import androidx.lifecycle.ViewModel
import com.example.mvvm_galvanquinonez.data.PokemonRepository
import com.example.mvvm_galvanquinonez.data.models.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PokemonViewModel: ViewModel() {
    val repository = PokemonRepository()

    private val _pokemons = MutableStateFlow<List<Pokemon>>(emptyList())
    val pokemons: StateFlow<List<Pokemon>> = _pokemons

    private val _number = MutableStateFlow<String>("")
    val number: StateFlow<String> = _number

    private val _name = MutableStateFlow<String>("")
    val name: StateFlow<String> = _name

    private val _type = MutableStateFlow<String>("")
    val type: StateFlow<String> = _type

    private val _description = MutableStateFlow<String>("")
    val description: StateFlow<String> = _description

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    fun onNameChange(value: String) { _name.value = value }
    fun onNumberChange(value: String) { _number.value = value }
    fun onTypeChange(value: String) { _type.value = value }
    fun onDescriptionChange(value: String) { _description.value = value }

    fun registerPokemon() {
        if (_name.value.isBlank() || _type.value.isBlank() || _description.value.isBlank()
            || _number.value.isBlank()) {
            _message.value = "Todos los campos son obligatorios."
            return
        }

        val numberInt = _number.value.toIntOrNull()
        if (numberInt == null) {
            _message.value = "El número de Pokedex debe ser un entero"
            return
        }

        val pokemon = Pokemon(
            number = numberInt,
            name = _name.value,
            type = _type.value,
            description = _description.value
        )

        repository.addPokemon(pokemon)

        _pokemons.value = repository.getPokemons()

        _name.value = ""
        _number.value = ""
        _type.value = ""
        _description.value = ""

        _message.value = "${pokemon.name} registrado!"
    }

    fun clearMessage() {
        _message.value = null
    }
}