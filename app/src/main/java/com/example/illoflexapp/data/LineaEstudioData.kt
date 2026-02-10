package com.example.illoflexapp.data

import com.example.illoflexapp.model.LineaEstudio
import com.example.illoflexapp.model.Perfil

class LineaEstudioData {

    fun loadLineas(perfil: Perfil): List<LineaEstudio> {
        return when (perfil) {

            Perfil.R -> listOf(
                LineaEstudio(
                    titulo = "Área tecnológica",
                    subtitulo = "Robótica / Automatización",
                    ciclosEjemplo = listOf(
                        "Automatización y Robótica Industrial",
                        "Mecatrónica Industrial",
                        "Sistemas Electrotécnicos y Automatizados"
                    )
                ),
                LineaEstudio(
                    titulo = "Instalaciones y mantenimiento",
                    subtitulo = "Electromecánica / Sistemas",
                    ciclosEjemplo = listOf(
                        "Mantenimiento Electromecánico",
                        "Instalaciones Eléctricas y Automáticas",
                        "Mantenimiento de Instalaciones Térmicas"
                    )
                ),
                LineaEstudio(
                    titulo = "Operaciones",
                    subtitulo = "Logística / Procesos",
                    ciclosEjemplo = listOf(
                        "Organización y Control de Obras",
                        "Transporte y Logística",
                        "Producción por Mecanizado"
                    )
                )
            )

            Perfil.I -> listOf(
                LineaEstudio(
                    titulo = "Informática",
                    subtitulo = "Programación / Datos",
                    ciclosEjemplo = listOf(
                        "Desarrollo de Aplicaciones Multiplataforma",
                        "Desarrollo de Aplicaciones Web",
                        "Administración de Sistemas Informáticos en Red"
                    )
                ),
                LineaEstudio(
                    titulo = "Ciencia aplicada",
                    subtitulo = "Laboratorio / Control",
                    ciclosEjemplo = listOf(
                        "Laboratorio de Análisis y Control de Calidad",
                        "Química Industrial",
                        "Fabricación de Productos Farmacéuticos"
                    )
                ),
                LineaEstudio(
                    titulo = "Sistemas",
                    subtitulo = "Redes / Ciberseguridad",
                    ciclosEjemplo = listOf(
                        "Administración de Sistemas Informáticos en Red",
                        "Sistemas de Telecomunicaciones e Informáticos",
                        "Ciberseguridad en Entornos de las Tecnologías de la Información"
                    )
                )
            )

            Perfil.A -> listOf(
                LineaEstudio(
                    titulo = "Diseño",
                    subtitulo = "Gráfico / UX",
                    ciclosEjemplo = listOf(
                        "Diseño y Edición de Publicaciones Impresas y Multimedia",
                        "Gráfica Publicitaria",
                        "Diseño de Interfaces Web"
                    )
                ),
                LineaEstudio(
                    titulo = "Audiovisual",
                    subtitulo = "Vídeo / Sonido",
                    ciclosEjemplo = listOf(
                        "Realización de Proyectos Audiovisuales y Espectáculos",
                        "Sonido para Audiovisuales y Espectáculos",
                        "Animaciones 3D, Juegos y Entornos Interactivos"
                    )
                ),
                LineaEstudio(
                    titulo = "Entornos interactivos",
                    subtitulo = "3D / Videojuegos",
                    ciclosEjemplo = listOf(
                        "Animaciones 3D, Juegos y Entornos Interactivos",
                        "Desarrollo de Videojuegos y Realidad Virtual",
                        "Diseño de Productos Gráficos"
                    )
                )
            )

            Perfil.S -> listOf(
                LineaEstudio(
                    titulo = "Servicios a la comunidad",
                    subtitulo = "Intervención / Mediación",
                    ciclosEjemplo = listOf(
                        "Integración Social",
                        "Promoción de Igualdad de Género",
                        "Educación y Control Ambiental"
                    )
                ),
                LineaEstudio(
                    titulo = "Educación",
                    subtitulo = "Infantil / Integración",
                    ciclosEjemplo = listOf(
                        "Educación Infantil",
                        "Integración Social",
                        "Mediación Comunicativa"
                    )
                ),
                LineaEstudio(
                    titulo = "Bienestar",
                    subtitulo = "Atención / Cuidados",
                    ciclosEjemplo = listOf(
                        "Atención a Personas en Situación de Dependencia",
                        "Cuidados Auxiliares de Enfermería",
                        "Farmacia y Parafarmacia"
                    )
                )
            )

            Perfil.E -> listOf(
                LineaEstudio(
                    titulo = "Marketing y ventas",
                    subtitulo = "Campañas / Estrategia",
                    ciclosEjemplo = listOf(
                        "Marketing y Publicidad",
                        "Gestión de Ventas y Espacios Comerciales",
                        "Comercio Internacional"
                    )
                ),
                LineaEstudio(
                    titulo = "Gestión",
                    subtitulo = "Empresa / Proyectos",
                    ciclosEjemplo = listOf(
                        "Administración y Finanzas",
                        "Asistencia a la Dirección",
                        "Gestión Administrativa"
                    )
                ),
                LineaEstudio(
                    titulo = "Comercio",
                    subtitulo = "Negociación / Cliente",
                    ciclosEjemplo = listOf(
                        "Comercio Internacional",
                        "Transporte y Logística",
                        "Actividades Comerciales"
                    )
                )
            )

            Perfil.C -> listOf(
                LineaEstudio(
                    titulo = "Administración",
                    subtitulo = "Finanzas / Contabilidad",
                    ciclosEjemplo = listOf(
                        "Administración y Finanzas",
                        "Gestión Administrativa",
                        "Asistencia a la Dirección"
                    )
                ),
                LineaEstudio(
                    titulo = "Procesos",
                    subtitulo = "Gestión / Oficina",
                    ciclosEjemplo = listOf(
                        "Gestión Administrativa",
                        "Administración y Finanzas",
                        "Documentación y Administración Sanitarias"
                    )
                ),
                LineaEstudio(
                    titulo = "Soporte",
                    subtitulo = "Operaciones / Sistemas",
                    ciclosEjemplo = listOf(
                        "Sistemas Microinformáticos y Redes",
                        "Administración de Sistemas Informáticos en Red",
                        "Gestión Administrativa"
                    )
                )
            )
        }
    }
}
