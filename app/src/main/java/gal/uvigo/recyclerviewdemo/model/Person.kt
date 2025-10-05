package gal.uvigo.recyclerviewdemo.model

import androidx.annotation.DrawableRes

data class Person(
    val name: String = "",
    val email: String? = null,
    @DrawableRes val imageResId: Int? = null
)

