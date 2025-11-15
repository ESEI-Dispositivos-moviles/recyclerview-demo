package gal.uvigo.recyclerviewdemo.model

// TODO 1: Introduce a sealed hierarchy so the adapter can distinguish between headers and person rows.
sealed class ListItem {
    data class Header(val title: String) : ListItem()
    data class PersonRow(val person: Person) : ListItem()
}
