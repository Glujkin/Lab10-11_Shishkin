package com.shishkin.lab10_11_shishkin.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Student (
    @DrawableRes val ImageResourceId: Int,
    @StringRes val name: Int,
    val age: Int,
    @StringRes val description: Int
)
