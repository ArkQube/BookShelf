package com.example.bookshelf.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.bookshelf.viewmodel.BookViewModel

@Composable
fun BookDetailScreen(
    bookId: Int,
    viewModel: BookViewModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val books by viewModel.allBooks.collectAsState()
    val book = books.find { it.id == bookId }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Book Details",
            style = MaterialTheme.typography.headlineSmall
        )

        if (book == null) {
            Text("Book not found.")
            OutlinedButton(onClick = onBack) {
                Text("Back")
            }
            return
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text("ID: ${book.id}")
                Text("Title: ${book.title}", style = MaterialTheme.typography.titleMedium)
                Text("Author: ${book.author}")
                Text("Category: ${book.category}")
                Text("Available Copies: ${book.availableCopies}")
                Text("Issued: ${if (book.isIssued) "Yes" else "No"}")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = {
                    if (book.availableCopies > 0) {
                        viewModel.updateBook(
                            book.copy(
                                availableCopies = book.availableCopies - 1,
                                isIssued = true
                            )
                        )
                        Toast.makeText(context, "Book issued", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "No copies left", Toast.LENGTH_SHORT).show()
                    }
                },
                enabled = book.availableCopies > 0,
                modifier = Modifier.weight(1f)
            ) {
                Text("Issue (-1)")
            }

            Button(
                onClick = {
                    viewModel.updateBook(
                        book.copy(
                            availableCopies = book.availableCopies + 1,
                            isIssued = false
                        )
                    )
                    Toast.makeText(context, "Book returned", Toast.LENGTH_SHORT).show()
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Return (+1)")
            }
        }

        Button(
            onClick = {
                viewModel.deleteBook(book)
                Toast.makeText(context, "Book deleted", Toast.LENGTH_SHORT).show()
                onBack()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Book")
        }

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
