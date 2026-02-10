package com.example.illoflexapp.model

data class Question (
    val textRes: Int,
    val dimension: Dimension,
    val options: List<Option>
)