package com.android.msdebt.viewModel.home

import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.core.content.edit
import androidx.lifecycle.ViewModel
import com.android.msdebt.data.models.DebtItem
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class DebtViewModel : ViewModel()  {
    private val _debtList = mutableStateListOf<DebtItem>()
    val debtList: List<DebtItem> = _debtList

    val pendingDebts: List<DebtItem>
        get() = _debtList.filter { !it.isDone }

    val doneDebts: List<DebtItem>
        get() = _debtList.filter { it.isDone }

    fun saveDebts(context: Context) {
        val prefs = context.getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
        val json = Json.encodeToString(_debtList.toList())
        prefs.edit { putString("todos", json) }
    }

    fun loadDebts(context: Context) {
        val prefs = context.getSharedPreferences("todo_prefs", Context.MODE_PRIVATE)
        val json = prefs.getString("todos", "[]") ?: "[]"
        _debtList.clear()
        _debtList.addAll(Json.decodeFromString<List<DebtItem>>(json))
    }
    fun addDebts(todo: DebtItem) {
        _debtList.add(todo)
    }

    fun updateDebts(updated: DebtItem) {
        _debtList.replaceAll { if (it.id == updated.id) updated else it }
    }

    fun removeDebts(id: String) {
        _debtList.removeIf { it.id == id }
    }

    fun toggleDone(id: String) {
        _debtList.replaceAll { if (it.id == id) it.copy(isDone = !it.isDone) else it }
    }


    fun findById(id: String): DebtItem? {
        return _debtList.find { it.id == id }
    }


}