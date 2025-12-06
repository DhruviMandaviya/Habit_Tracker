package com.example.dhruvi.to_doapp.domain
import java.time.DayOfWeek
import java.time.LocalDate


class GetWeekDatesUseCase {
        operator fun invoke(weekOffset: Int): List<LocalDate> {
            val today = LocalDate.now().plusWeeks(weekOffset.toLong())
            val startOfWeek = today.with(DayOfWeek.MONDAY)
            return (0..6).map { startOfWeek.plusDays(it.toLong()) }
        }

}