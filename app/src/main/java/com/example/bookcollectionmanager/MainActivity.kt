// Student ID: 2024eb02530
package com.example.bookcollectionmanager

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bookcollectionmanager.databinding.ActivityMainBinding

/**
 * MainActivity - The main entry point of the Book Collection Manager app.
 * Provides a form to collect book details (Book Title and Author Name)
 * and stores them in the SQLite database using DatabaseHelper.
 * Also provides navigation to BookListActivity to view all saved books.
 *
 * Student ID: 2024eb02530
 */
class MainActivity : AppCompatActivity() {

    // View Binding for activity_main.xml
    private lateinit var binding: ActivityMainBinding

    // Database helper instance for managing book records
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize DatabaseHelper
        databaseHelper = DatabaseHelper(this)

        // Set up Save Book button click listener
        binding.buttonSaveBook.setOnClickListener {
            saveBook()
        }

        // Set up View All Books button click listener
        binding.buttonViewAllBooks.setOnClickListener {
            // Navigate to BookListActivity
            val intent = Intent(this, BookListActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * Validates user input and saves the book to the database.
     * Displays a success message upon saving or an error message
     * if the fields are empty.
     */
    private fun saveBook() {
        val title = binding.editTextBookTitle.text.toString().trim()
        val author = binding.editTextAuthorName.text.toString().trim()

        // Validate input - both fields must be filled
        if (title.isEmpty() || author.isEmpty()) {
            Toast.makeText(
                this,
                getString(R.string.msg_fill_all_fields),
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        // Insert book into database
        val result = databaseHelper.insertBook(title, author)

        if (result != -1L) {
            // Success - show message and clear fields
            Toast.makeText(
                this,
                getString(R.string.msg_book_saved),
                Toast.LENGTH_SHORT
            ).show()

            // Clear the input fields after successful save
            binding.editTextBookTitle.text?.clear()
            binding.editTextAuthorName.text?.clear()

            // Clear focus from edit texts
            binding.editTextBookTitle.clearFocus()
            binding.editTextAuthorName.clearFocus()
        } else {
            // Error occurred while saving
            Toast.makeText(
                this,
                "Error saving book. Please try again.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
