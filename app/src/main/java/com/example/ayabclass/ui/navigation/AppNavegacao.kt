package com.example.ayabclass.ui.navigation


import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel // Importação CRÍTICA para o ViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.ayabclass.ui.screens.TelaAlunos
import com.example.ayabclass.ui.screens.TelaCadastro
import com.example.ayabclass.ui.viewModel.AlunosViewModel


@Composable
fun AppNavegacao(navController: NavHostController) {
    // 1. Instancia o ViewModel.
    // O Jetpack Compose vai gerenciar o ciclo de vida dele automaticamente.
    // Isso garante que a lista de alunos não se perca ao trocar de tela.
    val alunosViewModel: AlunosViewModel = viewModel()

    // 2. Configura o NavHost, que é o container que exibe as telas.
    // A "startDestination" é a primeira tela que o usuário verá.
    NavHost(navController = navController, startDestination = "tela_alunos") {

        // 3. Define a rota para a TELA DE LISTA DE ALUNOS ("tela_alunos")
        composable("tela_alunos") {
            TelaAlunos(
                // Passa a lista de alunos (que está dentro do ViewModel) para a tela.
                // O `.value` é necessário porque é um Estado (State).
                alunos = alunosViewModel.alunos.value,

                // Define o que acontece quando o botão de adicionar é clicado:
                // Navega para a rota "tela_cadastro".
                onNavegarParaCadastro = {
                    navController.navigate("tela_cadastro")
                }
            )
        }

        // 4. Define a rota para a TELA DE CADASTRO ("tela_cadastro")
        composable("tela_cadastro") {
            TelaCadastro(
                // Passa a lista de matérias disponíveis do ViewModel para a tela.
                materias = alunosViewModel.materiasDisponiveis,

                // Define o que acontece quando o botão "CADASTRAR" é clicado.
                onCadastrar = { nomeDoAluno, materiaSelecionada ->
                    // Chama a função no ViewModel para adicionar o novo aluno.
                    alunosViewModel.adicionarAluno(nomeDoAluno, materiaSelecionada)
                    // Volta para a tela anterior (a lista de alunos).
                    navController.popBackStack()
                },

                // Define o que acontece quando o botão de voltar é clicado.
                onVoltar = {
                    navController.popBackStack()
                }
            )
        }
    }
}