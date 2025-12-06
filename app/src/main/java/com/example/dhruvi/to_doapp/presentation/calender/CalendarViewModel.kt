package com.example.dhruvi.to_doapp.presentation.calender

import androidx.lifecycle.ViewModel
import com.example.dhruvi.to_doapp.domain.GetWeekDatesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate


data class CalendarUiState(
    val currentWeekOffset: Int = 0,
    val weekDates: List<LocalDate> = emptyList(),
    val selectedDate: LocalDate? = null
)

class CalendarViewModel(
    private val getWeekDatesUseCase: GetWeekDatesUseCase = GetWeekDatesUseCase()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUiState())
    val uiState: StateFlow<CalendarUiState> = _uiState.asStateFlow()

    init {
        updateWeek(0)
    }

    fun nextWeek() {
        val newOffset = _uiState.value.currentWeekOffset + 1
        updateWeek(newOffset)
    }

    fun previousWeek() {
        val newOffset = _uiState.value.currentWeekOffset - 1
        updateWeek(newOffset)
    }

    private fun updateWeek(offset: Int) {
        val dates = getWeekDatesUseCase(offset)
        _uiState.value = _uiState.value.copy(
            currentWeekOffset = offset,
            weekDates = dates,
            selectedDate = dates.first()
        )
    }

    fun onDateSelected(date: LocalDate) {
        _uiState.value = _uiState.value.copy(selectedDate = date)
    }

}