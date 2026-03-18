package com.gorbacheva.catalog_of_books_lab_8.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Books(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
) {
}