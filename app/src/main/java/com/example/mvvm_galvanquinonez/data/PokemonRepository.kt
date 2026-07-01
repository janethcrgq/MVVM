package com.example.mvvm_galvanquinonez.data

import com.example.mvvm_galvanquinonez.data.models.Pokemon

class PokemonRepository {
    private val pokemons= mutableListOf<Pokemon>()

    fun addPokemon(pokemon: Pokemon){
        pokemons.add(pokemon)
    }

    fun getPokemons(): List<Pokemon> = pokemons.toList()
}