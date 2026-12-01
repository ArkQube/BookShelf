package com.example.bookshelf.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book_table")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val author: String,
    val availableCopies: Int,
    val category: String, // Fiction, Technical, Reference
    val isIssued: Boolean = false
)
