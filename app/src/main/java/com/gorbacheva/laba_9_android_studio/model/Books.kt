package com.gorbacheva.laba_9_android_studio.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Books(
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
) {
}