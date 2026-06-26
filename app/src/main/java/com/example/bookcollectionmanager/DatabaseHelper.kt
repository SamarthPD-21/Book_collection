// Student ID: 2024eb02530
package com.example.bookcollectionmanager

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * DatabaseHelper class to manage the SQLite database for the Book Collection Manager app.
 * Handles creation of the Books table and provides methods to insert and retrieve book records.
 *
 * Table Structure:
 *   - id      (INTEGER, primary key, auto-increment)
 *   - title   (TEXT, stores the title of the book)
 *   - author  (TEXT, stores the author's name)
 *
 * Student ID: 2024eb02530
 */
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        // Database Info
        private const val DATABASE_NAME = "BookCollection.db"
        private const val DATABASE_VERSION = 1

        // Table & Columns
        private const val TABLE_BOOKS = "Books"
        private const val COLUMN_ID = "id"
        private const val COLUMN_TITLE = "title"
        private const val COLUMN_AUTHOR = "author"
    }

    /**
     * Called when the database is created for the first time.
     * Creates the Books table with id, title, and author columns.
     */
    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = """
            CREATE TABLE $TABLE_BOOKS (
                $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COLUMN_TITLE TEXT NOT NULL,
                $COLUMN_AUTHOR TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTableQuery)
    }

    /**
     * Called when the database needs to be upgraded.
     * Drops the existing table and recreates it.
     */
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BOOKS")
        onCreate(db)
    }

    /**
     * Inserts a new book record into the Books table.
     *
     * @param title  The title of the book.
     * @param author The author of the book.
     * @return The row ID of the newly inserted row, or -1 if an error occurred.
     */
    fun insertBook(title: String, author: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TITLE, title)
            put(COLUMN_AUTHOR, author)
        }
        val result = db.insert(TABLE_BOOKS, null, values)
        db.close()
        return result
    }

    /**
     * Retrieves all book records from the Books table.
     *
     * @return A list of Book objects containing all stored books.
     */
    fun getAllBooks(): List<Book> {
        val bookList = mutableListOf<Book>()
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_BOOKS ORDER BY $COLUMN_ID DESC"
        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
                val title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
                val author = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_AUTHOR))
                bookList.add(Book(id, title, author))
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return bookList
    }
}
