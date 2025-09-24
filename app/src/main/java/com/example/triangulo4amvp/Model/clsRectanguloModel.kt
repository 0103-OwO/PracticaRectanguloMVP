package com.example.triangulo4amvp.Model

import com.example.triangulo4amvp.Contract.rectanguloContrato
import kotlin.math.sqrt

class clsRectanguloModel: rectanguloContrato.RectanguloModelo{

    override fun CalcularArea(
        lado1: Float,
        lado2: Float,

    ): Float {
        val area: Float= lado1 * lado2
        return area
    }

    override fun CalcualrPerimetro(
        lado1: Float,
        lado2: Float,

    ): Float {
        return (lado1 * 2) + (lado2 * 2)
    }

    override fun VerificarRectangulo(
        lado1: Float,
        lado2: Float

    ): Boolean {
        if(lado1 != lado2)
            return true
        else
            return false
    }
}