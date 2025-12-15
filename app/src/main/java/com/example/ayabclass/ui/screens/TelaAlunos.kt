package com.example.ayabclass.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ayabclass.ui.viewModel.Aluno

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaAlunos(
    alunos: List<Aluno>,
    onNavegarParaCadastro: () -> Unit
) {
    Scaffold(
        topBar = {
            // A TopAppBar agora deve ser reconhecida
            TopAppBar(
                title = { Text("Diário de Classe") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavegarParaCadastro) {
                Text(" + ", fontSize = 24.sp) // Simples ícone de +
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            if (alunos.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Nenhum aluno cadastrado.")
                }
            } else {
                // LazyColumn é eficiente para listas, só renderiza os itens visíveis
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(alunos) { aluno ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(text = aluno.nome, fontWeight = FontWeight.Bold)
                                Text(text = "Matéria: ${aluno.materia}", fontSize = 14.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}


