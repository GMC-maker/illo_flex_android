package com.example.illoflexapp.data

import com.example.illoflexapp.model.FamiliaFp
import com.example.illoflexapp.model.Perfil

class FamiliaFpData {

    fun loadFamilias(perfil: Perfil): List<FamiliaFp> {
        return when (perfil) {
            Perfil.A -> listOf(
                FamiliaFp(
                    nombre = "Imagen y Sonido",
                    peso = 10,
                    ciclos = listOf(
                        "Animaciones 3D, Juegos y Entornos Interactivos",
                        "Realización de Proyectos Audiovisuales y Espectáculos",
                        "Producción de Audiovisuales y Espectáculos"
                    )
                ),
                FamiliaFp(
                    nombre = "Textil, Confección y Piel",
                    peso = 7,
                    ciclos = listOf(
                        "Vestuario a Medida y de Espectáculos",
                        "Patronaje y Moda",
                        "Calzado y Complementos de Moda"
                    )
                ),
                FamiliaFp(
                    nombre = "Sanidad",
                    peso = 5,
                    ciclos = listOf(
                        "Higiene Bucodental",
                        "Laboratorio Clínico y Biomédico",
                        "Imagen para el Diagnóstico y Medicina Nuclear"
                    )
                )
            ).sortedByDescending { it.peso }

            // Para el resto de perfiles, devolvemos algo básico por ahora
            else -> listOf(
                FamiliaFp(
                    nombre = "Familia ejemplo 1",
                    peso = 10,
                    ciclos = listOf("Ciclo 1", "Ciclo 2")
                ),
                FamiliaFp(
                    nombre = "Familia ejemplo 2",
                    peso = 7,
                    ciclos = listOf("Ciclo 3", "Ciclo 4")
                )
            ).sortedByDescending { it.peso }
        }
    }
}
