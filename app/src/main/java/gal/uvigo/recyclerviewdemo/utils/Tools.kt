package gal.uvigo.recyclerviewdemo.utils

import android.graphics.Bitmap
import android.widget.ImageView
import androidx.annotation.DrawableRes
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory
import com.bumptech.glide.Glide
import com.bumptech.glide.request.target.BitmapImageViewTarget
import java.util.Locale


fun String.toEmail(): String {
    return this.replace(" ".toRegex(), ".").lowercase(Locale.getDefault()) + "@mail.com"
}

// TODO 01. We already have defined an extension that draws an imageView as a round-shaped image
// TODO 2. Create a binding adapter attribute to display images with round shape. We define binding adapters in a separate file

fun ImageView.displayImageRound(@DrawableRes drawable: Int) {
    try {
        Glide.with(context).asBitmap().load(drawable).centerCrop()
            .into(object : BitmapImageViewTarget(this) {
                override fun setResource(resource: Bitmap?) {
                    val circularBitmapDrawable =
                        RoundedBitmapDrawableFactory.create(context.resources, resource)
                    circularBitmapDrawable.isCircular = true
                    setImageDrawable(circularBitmapDrawable)
                }
            })
    } catch (e: Exception) {
    }
}