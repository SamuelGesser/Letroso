package com.example.letroso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.letroso.ui.theme.LetrosoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

        }
    }
}

@Composable
fun roteamento() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ){
        composable("apresentacao") { telaApresentacao(navController = navController)}
        composable("jogoDiarios") { telaJogoDiario(navController = navController) }
        composable("jogoIlimitado") { telaJogoIlimitado(navController = navController)}
        composable("selecionarJogosAnterior") { telaSelecionarJogosAnteriores(navController = navController)}
        composable("rank") { telaRank(navController = navController)}
        composable("login") { telaLogin(navController = navController)}
        composable("administrador") { telaAdministrador(navController = navController)}
    }
}

@Composable
fun telaApresentacao(navController: NavController){
    
}

@Composable
fun telaJogoIlimitado(navController: NavController){

}

@Composable
fun telaJogoDiario(navController: NavController){
    
}

@Composable
fun telaSelecionarJogosAnteriores(navController: NavController){
    
}

@Composable
fun telaRank(navController: NavController){
    
}

@Composable
fun telaLogin(navController: NavController){
    
}

@Composable
fun telaAdministrador(navController: NavController){
    
}