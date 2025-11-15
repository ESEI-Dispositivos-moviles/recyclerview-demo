package gal.uvigo.recyclerviewdemo.utils

import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.databinding.BindingAdapter

// TODO 2. Create a binding adapter attribute to display images with round shape
@BindingAdapter("imageResource")
fun bindRoundImage(imageView: ImageView, @DrawableRes resId: Int) {
    imageView.displayImageRound(resId)
}
