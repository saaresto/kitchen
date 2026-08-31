package com.saaresto.kitchen.kitchenadmin.dto

import java.time.LocalDate
import java.time.LocalTime

data class DisabledDateRange(
    val date: LocalDate,
    val startTime: LocalTime,
    val endTime: LocalTime
)
