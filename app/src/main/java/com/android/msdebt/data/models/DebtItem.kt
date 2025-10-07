package com.android.msdebt.data.models

import kotlinx.serialization.Serializable

@Serializable
data class DebtItem(
    val id: String,
    val name: String,
    val category: String? = null,
    val amount: Int,
    val isDone: Boolean = false
)