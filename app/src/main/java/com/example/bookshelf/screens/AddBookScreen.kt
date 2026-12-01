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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.bookshelf.viewmodel.BookViewModel

@Composable
fun AddBookScreen(
    viewModel: BookViewModel,
    onSaved: () -> Unit
) {
    val context = LocalContext.current
    val categories = listOf("Fiction", "Technical", "Reference")

    var title by remember { mutableStateOf("") }
    var author by remember { mutableStateOf("") }
    var copiesText by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Fiction") }
    var showErrors by remember { mutableStateOf(false) }

    val titleValid = title.trim().length >= 2
    val authorValid = author.trim().length >= 3
    val copiesNum = copiesText.toIntOrNull()
    val copiesValid = copiesNum != null && copiesNum >= 1

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Add Book",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Book Title") },
            isError = showErrors && !titleValid,
            supportingText = {
                if (showErrors && !titleValid) Text("Enter at least 2 characters")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Author Name") },
            isError = showErrors && !authorValid,
            supportingText = {
                if (showErrors && !authorValid) Text("Enter at least 3 characters")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = copiesText,
            onValueChange = { copiesText = it },
            label = { Text("Initial Copies") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = showErrors && !copiesValid,
            supportingText = {
                if (showErrors && !copiesValid) Text("Enter copies >= 1")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Category", style = MaterialTheme.typography.titleMedium)
        categories.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = (category == option),
                        onClick = { category = option },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (category == option),
                    onClick = null
                )
                Text(text = option, modifier = Modifier.padding(start = 8.dp))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = {
                    title = ""
                    author = ""
                    copiesText = ""
                    category = "Fiction"
                    showErrors = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reset")
            }

            Button(
                onClick = {
                    showErrors = true
                    if (titleValid && authorValid && copiesValid) {
                        viewModel.addBook(title, author, copiesNum!!, category)
                        Toast.makeText(context, "Book saved", Toast.LENGTH_SHORT).show()
                        title = ""
                        author = ""
                        copiesText = ""
                        category = "Fiction"
                        showErrors = false
                        onSaved()
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Save Book")
            }
        }
    }
}
