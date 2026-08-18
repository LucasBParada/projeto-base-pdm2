package com.example.app_teste

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.app_teste.model.AlunoNormal
import com.example.app_teste.model.Calculadora
import com.example.app_teste.model.Curso
import com.example.app_teste.model.calculoSalario
import com.example.app_teste.ui.theme.ApptesteTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ApptesteTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    // Criando o aluno
                    val aluno = AlunoNormal(
                        nome = "Lucas",
                        idade = 20
                    )

                    // Chamando a função apresentar()
                    aluno.apresentar()

                    // Criando um curso
                    val cursoTeste = Curso(
                        id = 1,
                        titulo = "PDM2",
                        descricao = ""
                    )

                    // Fazendo uma cópia do curso
                    val cursoCopiado = cursoTeste.copy()

                    // Chamando a função lambda
                    exemploLambda()

                    //Função calculadora
                    calculoSalario(5000.0)

                    //Função Token
                    validarAcesso(token = "123")

                    //Calculadora
                    calcularFatura(150.00, 0.85)

                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    name: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = "Olá $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ApptesteTheme {
        Greeting("Android")
    }
}

fun validarAcesso(token: String){
    println(token.length)
    if(token.length > 10){
        println("Autorizado")
    }else if(token.length in 3..5){
        println("Token muito curto")
    }
    else{
        println("Negado")
    }
}

// Função lambda
fun exemploLambda() {
    val numeros = listOf(1,2,3,4)
    val quadrados = numeros.map { it * it }
    println("Valor dos números quadrados:" + quadrados)

    val todosNumeros = listOf(1,2,3,4,5,6,7,8,9,10)
    val pares = todosNumeros.filter { it %2 == 0 }
    println("Valores pares:" + pares)

    numeros.filter { it > 2 }.map { it * 10 }.forEach{println("Valor:$it")}

}

fun calcularFatura(consumoKwh: Double, precoKwh: Double):Double{
    val ValorFinal:Double
    if(consumoKwh > 150.00){
        ValorFinal = (consumoKwh * precoKwh) * 1.10
        println("Seu valor eh" + ValorFinal)
    }else{
        ValorFinal = consumoKwh * precoKwh
        println("Seu valor eh" + ValorFinal)
    }

    return ValorFinal
}