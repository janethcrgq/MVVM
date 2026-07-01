package com.example.mvvm_galvanquinonez.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mvvm_galvanquinonez.ui.theme.MVVM_GalvanQuinonezTheme
import com.example.mvvm_galvanquinonez.viewModel.PokemonViewModel

@Composable
fun RegisterPokemonScreen(
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier,
    vm: PokemonViewModel = viewModel()
) {
    val name by vm.name.collectAsState()
    val number by vm.number.collectAsState()
    val type by vm.type.collectAsState()
    val description by vm.description.collectAsState()
    val pokemons by vm.pokemons.collectAsState()
    val message by vm.message.collectAsState()

    LaunchedEffect(message) {
        message?.let {
            snackbarHostState.showSnackbar(it)
            vm.clearMessage()
        }
    }

    Column(modifier.fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {

        Text("Registrar Pokemon",
            style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = name,
            onValueChange = { vm.onNameChange(it) },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = number,
            onValueChange = { vm.onNumberChange(it) },
            label = { Text("Número") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = type,
            onValueChange = { vm.onTypeChange(it) },
            label = { Text("Tipo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { vm.onDescriptionChange(it) },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.registerPokemon() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }

        HorizontalDivider(modifier = Modifier.fillMaxWidth())

        Text(
            "Pokemon registrados (${pokemons.size})",
            style = MaterialTheme.typography.titleMedium
        )

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(pokemons) { pokemon ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(
                            "#${pokemon.number} ${pokemon.name}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            "Tipo: ${pokemon.type}",
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            pokemon.description,
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PokemonRegisterScreenPreview() {
    MVVM_GalvanQuinonezTheme {
        val snackbarHostState = remember { SnackbarHostState() }

        RegisterPokemonScreen(
            snackbarHostState
        )
    }
}