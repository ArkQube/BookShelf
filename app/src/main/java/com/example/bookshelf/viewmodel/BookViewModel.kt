package com.example.bookshelf.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.Book
import com.example.bookshelf.data.LibraryDatabase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BookViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = LibraryDatabase.getDatabase(application).bookDao()

    val allBooks: StateFlow<List<Book>> = dao.getAllBooks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addBook(title: String, author: String, copies: Int, category: String) {
        viewModelScope.launch {
            dao.insertBook(
                Book(
                    title = title.trim(),
                    author = author.trim(),
                    availableCopies = copies,
                    category = category
                )
            )
        }
    }

    fun updateBook(book: Book) {
        viewModelScope.launch {
            dao.updateBook(book)
        }
    }

    fun deleteBook(book: Book) {
        viewModelScope.launch {
            dao.deleteBook(book)
        }
    }
}
