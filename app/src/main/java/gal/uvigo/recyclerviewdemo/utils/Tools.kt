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

// TODO 1. Create an ImageView extension that we can reuse from a binding adapter to render circular avatars.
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
