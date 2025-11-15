package gal.uvigo.recyclerviewdemo.data

import android.content.Context
import gal.uvigo.recyclerviewdemo.R
import gal.uvigo.recyclerviewdemo.model.Person
import gal.uvigo.recyclerviewdemo.utils.toEmail

object DataGenerator {
    /**
     * Generate dummy data people
     *
     * @param ctx android context
     * @return list of object
     */
    fun getPeopleData(ctx: Context): List<Person> {
        val items = mutableListOf<Person>()
        val resources = ctx.resources
        val imageArray = resources.obtainTypedArray(R.array.people_images)
        val nameArray = resources.getStringArray(R.array.people_names)

        for (i in 0 until imageArray.length()) {
            val name = nameArray[i]
            val imageResId = imageArray.getResourceId(i, -1)
            items.add(Person(name, name.toEmail(), imageResId))
        }

        imageArray.recycle()
        items.shuffle()
        return items
    }
}
