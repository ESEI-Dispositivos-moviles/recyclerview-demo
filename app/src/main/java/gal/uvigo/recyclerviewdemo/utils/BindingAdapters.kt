package gal.uvigo.recyclerviewdemo.utils

import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.DrawableRes
import androidx.databinding.BindingAdapter

@BindingAdapter("imageResource")
fun bindRoundImage(imageView: ImageView, @DrawableRes resId: Int) {
    imageView.displayImageRound(resId)
}
