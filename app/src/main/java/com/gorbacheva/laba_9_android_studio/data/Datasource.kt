package com.gorbacheva.laba_9_android_studio.data

import com.gorbacheva.laba_9_android_studio.R
import com.gorbacheva.laba_9_android_studio.model.Books

class Datasource {
    fun loadBooksList(): List<Books> {
        return listOf(
            Books(
                descriptionResourceId = R.string.author1,
                imageResourceId = R.drawable.item1
            ),
            Books(
                descriptionResourceId = R.string.author2,
                imageResourceId = R.drawable.item2
            ),
            Books(
                descriptionResourceId = R.string.author3,
                imageResourceId = R.drawable.item3
            ),
            Books(
                descriptionResourceId = R.string.author4,
                imageResourceId = R.drawable.item4
            ),
            Books(
                descriptionResourceId = R.string.author5,
                imageResourceId = R.drawable.item5
            ),
            Books(
                descriptionResourceId = R.string.author6,
                imageResourceId = R.drawable.item6
            ),
            Books(
                descriptionResourceId = R.string.author7,
                imageResourceId = R.drawable.item7
            ),
            Books(
                descriptionResourceId = R.string.author8,
                imageResourceId = R.drawable.item8
            ),
            Books(
                descriptionResourceId = R.string.author9,
                imageResourceId = R.drawable.item9
            ),
            Books(
                descriptionResourceId = R.string.author10,
                imageResourceId = R.drawable.item10
            ),
        )
    }
}