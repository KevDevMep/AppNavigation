package com.example.appnavigation.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Map(
    @StringRes val stringResourceId: Int,
    @DrawableRes val imageResourceId: Int
)
