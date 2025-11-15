package gal.uvigo.recyclerviewdemo.data

import android.content.Context
import gal.uvigo.recyclerviewdemo.R
import gal.uvigo.recyclerviewdemo.model.Person
import gal.uvigo.recyclerviewdemo.utils.toEmail
import kotlin.random.Random

// TODO 01. We are using the DataGenerator as data source.
//  It supplies RecyclerView with item content.
//  Specifically it generates a people collection
//  Each person is represented by an instance of People class, which encloses the name,
//  the image id, the image drawable and the email of that person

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

    fun getRandomPerson(ctx: Context): Person {
        val resources = ctx.resources
        val imageArray = resources.obtainTypedArray(R.array.people_images)
        val nameArray = resources.getStringArray(R.array.people_names)
        require(imageArray.length() > 0) { "People arrays must not be empty" }
        val index = Random.nextInt(imageArray.length())
        val name = nameArray[index]
        val imageResId = imageArray.getResourceId(index, -1)
        imageArray.recycle()
        return Person(name, name.toEmail(), imageResId)
    }
}
