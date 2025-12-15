package com.example.ayabclass.ui.viewModel


import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel


data class Aluno(
    val nome: String,
    val materia: String
)

// 2. Nosso ViewModel
class AlunosViewModel : ViewModel() {


    val materiasDisponiveis = listOf("Matemática", "Português", "Ciência", "História")

    val alunos = mutableStateOf<List<Aluno>>(emptyList())

    fun adicionarAluno(nome: String, materia: String) {
        if (nome.isNotBlank() && materia.isNotBlank()) {
            val novoAluno = Aluno(nome = nome, materia = materia)
            // Adiciona o novo aluno à lista existente
            alunos.value = alunos.value + novoAluno
        }
    }
}
