package com.example.mimix.HightScore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.example.mimix.App
import com.example.mimix.data.HightScoreDB
import com.example.mimix.data.HightScoreEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HightScoreViewModel(private val database: HightScoreDB): ViewModel() {

    private val _highScores = MutableStateFlow<List<HightScoreEntity>>(emptyList())
    val highScores: StateFlow<List<HightScoreEntity>> = _highScores.asStateFlow()
    private val _isNewRecord = MutableStateFlow(false)

    init {
        loadHighScores()
    }

    private fun loadHighScores() {
        viewModelScope.launch {
            database.dao.getItems().collect { scores ->
                _highScores.value = scores
            }
        }
    }

    suspend fun checkAndInsertHighScore(score: Int): Boolean {
        val currentScores = _highScores.value

        val isNewRecord = when {
            currentScores.isEmpty() -> true
            else -> {
                !currentScores.any { it.hightScore >= score }
            }
        }
        val exactScoreExists = currentScores.any { it.hightScore == score }

        if (isNewRecord && !exactScoreExists) {
            val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
            val currentDate = dateFormat.format(Date())

            val highScoreEntity = HightScoreEntity(
                hightScore = score,
                data = currentDate
            )

            database.dao.insertItems(highScoreEntity)

            _isNewRecord.value = true
            return true
        }

        _isNewRecord.value = false
        return false
    }

    companion object {
        val factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val database = (checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY]) as App).database
                return HightScoreViewModel(database) as T
            }
        }
    }
}