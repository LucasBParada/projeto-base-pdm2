package com.example.app_teste.model

class Calculadora (
    salarioBruto: Double,
)

fun calculoSalario(salarioBruto: Double){
    var aliquota: Double
    var imposto: Double

    if(salarioBruto <= 2600.0) {
        aliquota = 0.0
        imposto = salarioBruto * 0.0 / 100
        println("Seu imposto é:"+imposto)

    }
    if(salarioBruto in 2600.0..2900.0){
        aliquota = 7.5
        imposto = salarioBruto * 7.5 / 100
        println("Seu imposto é:"+imposto)
    }
    if(salarioBruto >= 2900.0){
        aliquota = 15.0
        imposto = salarioBruto * 15.0 / 100
        println("Seu imposto é:"+imposto)
    }

}

