package gal.uvigo.recyclerviewdemo.utils

import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.databinding.BindingAdapter

@BindingAdapter("imageResource")
fun ImageView.bindImageResource(@DrawableRes resId: Int?) {
    if (resId != null && resId != 0) {
        displayImageRound(resId)
    } else {
        setImageDrawable(null)
    }
}
