package com.example.illoflexapp

import android.os.Bundle
import androidx.compose.ui.unit.dp
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.IconButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.illoflexapp.data.LineaEstudioData
import com.example.illoflexapp.data.QuestionData
//import com.example.illoflexapp.drawable
import com.example.illoflexapp.model.Perfil
import com.example.illoflexapp.ui.theme.IlloFlexAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

                App()

        }
    }
}

@Composable
fun App() {
    var darkTheme by remember { mutableStateOf(false) }
    var currentScreen by remember { mutableStateOf(Screen.TEST) }
    var finalPerfil by remember { mutableStateOf<Perfil?>(null) }


    IlloFlexAppTheme(darkTheme = darkTheme) {
        when (currentScreen) {

            Screen.TEST -> QuestionScreen(
                onFinish = { perfil ->
                    finalPerfil = perfil
                    currentScreen = Screen.RESULTADOS
                }
            )

            Screen.RESULTADOS -> ResultScreen(
                perfil = finalPerfil!!,
                onNext = { currentScreen = Screen.FP },
                onRestart = {
                    finalPerfil = null
                    currentScreen = Screen.TEST
                },
                darkTheme = darkTheme,
                onToggleTheme = {darkTheme = !darkTheme}
            )

            Screen.FP -> {
                FpScreen(
                    perfil = finalPerfil!!,
                    onBack = { currentScreen = Screen.RESULTADOS },
                    darkTheme = darkTheme,
                    onToggleTheme = {darkTheme = !darkTheme}
                )
            }
        }
    }
}
@Composable
fun QuestionScreen(
    onFinish: (Perfil) -> Unit
) {
    var started by remember { mutableStateOf(false) }
    //aqui voy guardando el # de pregunta
    var currentQuestionIndex by remember { mutableStateOf(0) }

    //carga las preguntas como en AffirmationsApp
    val questions = remember { QuestionData().loadQuestions() }

    //el índice de cada pregunta lo llama a medida que avanza
    val question = questions[currentQuestionIndex]

    //aqui tiene la posibilidad de marcar 2 opciones y desmarcar si es otra opcion
    var selectedOptions by remember { mutableStateOf(setOf<Int>()) }

    //guarda las respuestas (pregunta, 2 opciones )
    var answers by remember { mutableStateOf(mutableMapOf<Int, Set<Int>>()) }

    val density = LocalDensity.current
    val tileSizeDp = 120.dp
    val stepYDp = 102.dp
    val alphaTile = 0.18f

    if (!started) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Fondo con un toque de color (como “niebla” verde suave)
            Image(
                painter = painterResource(id = R.drawable.logo_illo_background), // <-- tu PNG de Paint
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.35f
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)),


            )



            // 3) Contenido encima
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
            ) {
                Text(
                    text = "Test vocacional",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(Modifier.height(36.dp))

                Button(
                    onClick = { started = true },
                    modifier = Modifier.size(170.dp),
                    shape = CircleShape
                    
                ) {
                    Text(
                        text = "Iniciar\nTest",
                        style = MaterialTheme.typography.titleLarge,
                        textAlign = TextAlign.Center,
                        lineHeight = 26.sp
                    )
                }
            }
        }
        return
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Text(
            text = "Pregunta ${currentQuestionIndex + 1} de ${questions.size}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 8.dp, bottom = 8.dp)
        )
        LinearProgressIndicator(
            progress = {
                (currentQuestionIndex + 1) / questions.size.toFloat()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp)
        )

        Text(
            text = stringResource(id = question.textRes),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        question.options.forEachIndexed { index, option ->

            val isSelected = selectedOptions.contains(index)
            val shape = MaterialTheme.shapes.small

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
                    .clickable {
                        selectedOptions = if (isSelected) {
                            selectedOptions - index
                        } else {
                            if (selectedOptions.size < 2) selectedOptions + index else selectedOptions
                        }
                    },
                shape = MaterialTheme.shapes.small,
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                border = BorderStroke(1.dp, Color.LightGray),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected)
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
                    else
                        MaterialTheme.colorScheme.surface
                )
            ) {
                Text(
                    text = stringResource(id = option.textRes),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(14.dp)
                )
            }

        }

        Spacer(modifier = Modifier.padding(bottom = 24.dp))

        Button(
            onClick = {
                answers = answers.toMutableMap().apply {
                    put(currentQuestionIndex, selectedOptions)
                }

                //Pasa a la siguiente pregunta:
                if (currentQuestionIndex < questions.size - 1) {
                    currentQuestionIndex++
                    selectedOptions = emptySet()
                } else {
                    //calculamos los resultados del perfil
                    // 1) Score: puntos obtenidos por perfil según respuestas
                    val score = mutableMapOf(
                        Perfil.R to 0,
                        Perfil.I to 0,
                        Perfil.A to 0,
                        Perfil.S to 0,
                        Perfil.E to 0,
                        Perfil.C to 0,
                    )

                    // Por cada K(indice de la pregunta),V(2 options seleccionados)
                    answers.forEach { (questionIndex, selectedIndexes) ->
                        val q = questions[questionIndex]
                        selectedIndexes.forEach { optionIndex ->
                            val perfilSel = q.options[optionIndex].perfil
                            score[perfilSel] = score[perfilSel]!! + 1
                        }
                    }

                    // 2) Opportunities: cuántas veces aparece cada perfil en el banco (todas las opciones)
                    val opportunities = mutableMapOf(
                        Perfil.R to 0,
                        Perfil.I to 0,
                        Perfil.A to 0,
                        Perfil.S to 0,
                        Perfil.E to 0,
                        Perfil.C to 0,
                    )

                    questions.forEach { q ->
                        q.options.forEach { opt ->
                            opportunities[opt.perfil] = opportunities[opt.perfil]!! + 1
                        }
                    }

                    // 3) Elegir el perfil con mejor ratio = score / opportunities
                    var bestPerfil: Perfil? = null
                    var bestRatio = -1f
                    var bestScore = -1

                    for (perfilKey in score.keys) {
                        val opp = opportunities[perfilKey] ?: 0
                        if (opp > 0) {
                            val ratio = score[perfilKey]!!.toFloat() / opp.toFloat()
                            val sc = score[perfilKey]!!
                            if (ratio > bestRatio || (ratio == bestRatio && sc > bestScore)) {
                                bestRatio = ratio
                                bestPerfil = perfilKey
                                bestScore = sc
                            }
                        }
                    }

                    if (bestPerfil != null) {
                        onFinish(bestPerfil!!)
                    }


                }
            },
            modifier = Modifier.fillMaxWidth(),
            //habilita el boton solo si ha seleccionado 2 opciones
            enabled = selectedOptions.size == 2
        ) {
            Text("Siguiente")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IlloFlexTopBar(
    title: String,
    showBack: Boolean = false,
    onBack: (() -> Unit)? = null,
    darkTheme: Boolean = false,
    onToggleTheme: (()->Unit)? = null
) {
    CenterAlignedTopAppBar(
        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars),
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(title)
                Spacer(Modifier.width(10.dp))
                Image(
                    painter = painterResource(id = R.drawable.logo_illo),
                    contentDescription = "IlloFlex",
                    modifier = Modifier.size(28.dp)
                )


            }
        },
        navigationIcon = {
            if (showBack && onBack != null) {
                TextButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Atrás"
                    )
                    Spacer(Modifier.width(2.dp))
                    //Text("Atrás")
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),

        actions = {
            if (onToggleTheme != null) {
                IconButton(onClick = onToggleTheme) {
                    Icon(
                        imageVector = if (darkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                        contentDescription = "Cambiar tema"
                    )
                }
            }
        }
    )
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    perfil: Perfil,
    onNext: () -> Unit,
    onRestart: () -> Unit,
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    Scaffold(
        topBar = {
            IlloFlexTopBar(
                title = "Resultados",
                darkTheme= darkTheme,
                onToggleTheme= onToggleTheme
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // (Aquí luego irá en el futuro una rosca con resultados)


            Spacer(modifier = Modifier.height(12.dp))

            ResultCard(
                perfil = perfil
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = onNext) {
                Text("Ver ciclos recomendados")
            }

            TextButton(onClick = onRestart) {
                Text("Nuevo Intento")
            }

        }


    }
}


@Composable
fun ResultCard(
    perfil: Perfil,
    porcentaje: Int? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant)

    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Tu perfil principal es:",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = stringResource(id = perfilToTexto(perfil)),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            if (porcentaje != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Afinidad: $porcentaje%",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(id = descripcionPerfil(perfil)),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Justify
            )
        }
    }
}

fun perfilToTexto(perfil: Perfil): Int {
    return when (perfil) {
        Perfil.R -> R.string.perfil_r
        Perfil.I -> R.string.perfil_i
        Perfil.A -> R.string.perfil_a
        Perfil.S -> R.string.perfil_s
        Perfil.E -> R.string.perfil_e
        Perfil.C -> R.string.perfil_c
    }
}

fun descripcionPerfil(perfil: Perfil): Int {
    return when (perfil) {
        Perfil.R -> R.string.desc_r
        Perfil.I -> R.string.desc_i
        Perfil.A -> R.string.desc_a
        Perfil.S -> R.string.desc_s
        Perfil.E -> R.string.desc_e
        Perfil.C -> R.string.desc_c
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FpScreen(
    perfil: Perfil,
    onBack: () -> Unit,
    darkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val lineas = remember(perfil) { LineaEstudioData().loadLineas(perfil) }

    Scaffold(
        topBar = {
            IlloFlexTopBar(
                title = "Recomendaciones",
                showBack = true,
                onBack = onBack,
                darkTheme=darkTheme,
                onToggleTheme = onToggleTheme
            )
        }
    )
    { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(24.dp)
        ) {
            Text(
                text = "Según tu perfil ${stringResource(id = perfilToTexto(perfil))} te sugerimos:",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(lineas) { item ->
                    LineaCard(
                        titulo = item.titulo,
                        subtitulo = item.subtitulo,
                        ciclos = item.ciclosEjemplo
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}


@Composable
fun LineaCard(
    titulo: String,
    subtitulo: String,
    ciclos: List<String>
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
        containerColor = MaterialTheme.colorScheme.surface
                )
    ) {
        Column(modifier = Modifier.padding(16.dp)
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio= Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
        ) {

            Text(text = titulo, style = MaterialTheme.typography.titleMedium)

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = subtitulo,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                onClick = { expanded = !expanded },
                contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
            ) {
                Text(if (expanded) "Ocultar ciclos" else "Ver ciclos")

                Spacer(modifier = Modifier.width(6.dp))

                Icon(
                    imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier
                        .background(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = CircleShape
                        )
                        .padding(2.dp)
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))

                ciclos.take(3).forEach { ciclo ->
                    Text(
                        text = "• $ciclo",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = {
                        // TODO: más adelante mostrar lista completa / pantalla / modal
                    },
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                ) {
                    Text("Ver +")
                }
            }
        }
    }
}
