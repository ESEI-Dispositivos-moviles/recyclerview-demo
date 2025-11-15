package gal.uvigo.recyclerviewdemo.utils

import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.databinding.BindingAdapter

@BindingAdapter("imageResource")
fun bindRoundImage(imageView: ImageView, @DrawableRes resId: Int?) {
    if (resId != null) {
        imageView.displayImageRound(resId)
    } else {
        imageView.setImageDrawable(null)
    }
}
