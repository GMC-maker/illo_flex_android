package com.example.illoflexapp.data

import com.example.illoflexapp.R
import com.example.illoflexapp.model.Dimension
import com.example.illoflexapp.model.Option
import com.example.illoflexapp.model.Perfil
import com.example.illoflexapp.model.Question

class QuestionData {
    fun loadQuestions(): List<Question> {
        return listOf(

            Question(
                textRes = R.string.q1,
                dimension = Dimension.INTERES,
                options = listOf(
                    Option(R.string.q1_r1, Perfil.A),
                    Option(R.string.q1_r2, Perfil.S),
                    Option(R.string.q1_r3, Perfil.E),
                    Option(R.string.q1_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q2,
                dimension = Dimension.HABILIDAD,
                options = listOf(
                    Option(R.string.q2_r1, Perfil.I),
                    Option(R.string.q2_r2, Perfil.S),
                    Option(R.string.q2_r3, Perfil.E),
                    Option(R.string.q2_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q3,
                dimension = Dimension.AUTOIMAGEN,
                options = listOf(
                    Option(R.string.q3_r1, Perfil.I),
                    Option(R.string.q3_r2, Perfil.A),
                    Option(R.string.q3_r3, Perfil.S),
                    Option(R.string.q3_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q4,
                dimension = Dimension.INTERES,
                options = listOf(
                    Option(R.string.q4_r1, Perfil.R),
                    Option(R.string.q4_r2, Perfil.A),
                    Option(R.string.q4_r3, Perfil.S),
                    Option(R.string.q4_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q5,
                dimension = Dimension.PREFERENCIA,
                options = listOf(
                    Option(R.string.q5_r1, Perfil.R),
                    Option(R.string.q5_r2, Perfil.A),
                    Option(R.string.q5_r3, Perfil.S),
                    Option(R.string.q5_r4, Perfil.C)
                )

            ),

            Question(
                textRes = R.string.q6,
                dimension = Dimension.HABILIDAD,
                options = listOf(
                    Option(R.string.q6_r1, Perfil.R),
                    Option(R.string.q6_r2, Perfil.I),
                    Option(R.string.q6_r3, Perfil.S),
                    Option(R.string.q6_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q7,
                dimension = Dimension.PREFERENCIA,
                options = listOf(
                    Option(R.string.q7_r1, Perfil.I),
                    Option(R.string.q7_r2, Perfil.S),
                    Option(R.string.q7_r3, Perfil.A),
                    Option(R.string.q7_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q8,
                dimension = Dimension.INTERES,
                options = listOf(
                    Option(R.string.q8_r1, Perfil.R),
                    Option(R.string.q8_r2, Perfil.A),
                    Option(R.string.q8_r3, Perfil.S),
                    Option(R.string.q8_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q9,
                dimension = Dimension.PREFERENCIA,
                options = listOf(
                    Option(R.string.q9_r1, Perfil.R),
                    Option(R.string.q9_r2, Perfil.A),
                    Option(R.string.q9_r3, Perfil.S),
                    Option(R.string.q9_r4, Perfil.E)
                )
            ),

            Question(
                textRes = R.string.q10,
                dimension = Dimension.HABILIDAD,
                options = listOf(
                    Option(R.string.q10_r1, Perfil.R),
                    Option(R.string.q10_r2, Perfil.I),
                    Option(R.string.q10_r3, Perfil.E),
                    Option(R.string.q10_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q11,
                dimension = Dimension.AUTOIMAGEN,
                options = listOf(
                    Option(R.string.q11_r1, Perfil.R),
                    Option(R.string.q11_r2, Perfil.S),
                    Option(R.string.q11_r3, Perfil.A),
                    Option(R.string.q11_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q12,
                dimension = Dimension.PREFERENCIA,
                options = listOf(
                    Option(R.string.q12_r1, Perfil.R),
                    Option(R.string.q12_r2, Perfil.I),
                    Option(R.string.q12_r3, Perfil.S),
                    Option(R.string.q12_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q13,
                dimension = Dimension.HABILIDAD,
                options = listOf(
                    Option(R.string.q13_r1, Perfil.R),
                    Option(R.string.q13_r2, Perfil.I),
                    Option(R.string.q13_r3, Perfil.A),
                    Option(R.string.q13_r4, Perfil.C)
                )
            ),

            Question(
                textRes = R.string.q14,
                dimension = Dimension.INTERES,
                options = listOf(
                    Option(R.string.q14_r1, Perfil.R),
                    Option(R.string.q14_r2, Perfil.I),
                    Option(R.string.q14_r3, Perfil.A),
                    Option(R.string.q14_r4, Perfil.S)
                )
            ),

            Question(
                textRes = R.string.q15,
                dimension = Dimension.AUTOIMAGEN,
                options = listOf(
                    Option(R.string.q15_r1, Perfil.I),
                    Option(R.string.q15_r2, Perfil.S),
                    Option(R.string.q15_r3, Perfil.A),
                    Option(R.string.q15_r4, Perfil.C)
                )
            )
        )
    }
}