package com.example.ayabclass.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastro(
    materias: List<String>,
    onCadastrar: (String, String) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var materiaSelecionada by remember { mutableStateOf("") }
    var expandido by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cadastrar Novo Aluno") },
                navigationIcon = {
                    Button(onClick = onVoltar) {
                        Text("<")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome do Aluno") },
                modifier = Modifier.fillMaxWidth()
            )


            ExposedDropdownMenuBox(
                expanded = expandido,
                onExpandedChange = { expandido = !expandido }
            ) {
                OutlinedTextField(
                    value = materiaSelecionada,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Matéria") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false }
                ) {
                    materias.forEach { materia ->
                        DropdownMenuItem(
                            text = { Text(materia) },
                            onClick = {
                                materiaSelecionada = materia
                                expandido = false
                            }
                        )
                    }
                }
            }

            Button(
                onClick = { onCadastrar(nome, materiaSelecionada) },
                modifier = Modifier.fillMaxWidth(),
                enabled = nome.isNotBlank() && materiaSelecionada.isNotBlank()
            ) {
                Text("CADASTRAR")
            }
        }
    }
}
