package com.gorbacheva.catalog_of_books_lab_8.data

import com.gorbacheva.catalog_of_books_lab_8.R
import com.gorbacheva.catalog_of_books_lab_8.model.Books

class Datasource {
    fun loadBooksList(): List<Books> {
        return listOf(
            Books(
                titleResourceId = R.string.name1,
                descriptionResourceId = R.string.author1,
                imageResourceId = R.drawable.item1
            ),
            Books(
                titleResourceId = R.string.name2,
                descriptionResourceId = R.string.author2,
                imageResourceId = R.drawable.item2
            ),
            Books(
                titleResourceId = R.string.name3,
                descriptionResourceId = R.string.author3,
                imageResourceId = R.drawable.item3
            ),
            Books(
                titleResourceId = R.string.name4,
                descriptionResourceId = R.string.author4,
                imageResourceId = R.drawable.item4
            ),
            Books(
                titleResourceId = R.string.name5,
                descriptionResourceId = R.string.author5,
                imageResourceId = R.drawable.item5
            ),
            Books(
                titleResourceId = R.string.name6,
                descriptionResourceId = R.string.author6,
                imageResourceId = R.drawable.item6
            ),
            Books(
                titleResourceId = R.string.name7,
                descriptionResourceId = R.string.author7,
                imageResourceId = R.drawable.item7
            ),
            Books(
                titleResourceId = R.string.name8,
                descriptionResourceId = R.string.author8,
                imageResourceId = R.drawable.item8
            ),
            Books(
                titleResourceId = R.string.name9,
                descriptionResourceId = R.string.author9,
                imageResourceId = R.drawable.item9
            ),
            Books(
                titleResourceId = R.string.name10,
                descriptionResourceId = R.string.author10,
                imageResourceId = R.drawable.item10
            )
        )
    }
}