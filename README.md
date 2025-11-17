# RecyclerView Demo

This Android Studio project walks through building a modern `RecyclerView` screen in Kotlin step by step. It starts with an empty scaffold and gradually adds an adapter, `ListAdapter`/`DiffUtil`, data binding, multiple view types with headers, and swipe-to-delete interactions powered by `ItemTouchHelper`. Dummy people data (names, avatars, emails) is provided by `DataGenerator` and vector/bitmap assets under `app/src/main/res`.

## Tech highlights
- Android Gradle Plugin with Kotlin DSL, Material 3 widgets, and AndroidX components (minSdk 26, targetSdk 34).
- `RecyclerView`, `ListAdapter`, and `DiffUtil` for efficient list rendering (`app/src/main/java/gal/uvigo/recyclerviewdemo/adapter`).
- View/Data Binding plus custom binding adapters to render circular avatars with Glide (`utils/BindingAdapters.kt`, `utils/Tools.kt` in later branches).
- Sample data generation (`data/DataGenerator.kt`) and model layer (`model/Person.kt`, `model/ListItem.kt`).
- Gradle version catalogs (`gradle/libs.versions.toml`) for dependency management.

## Running the project
1. Clone the repository and open it in Android Studio Flamingo or newer.
2. Checkout the branch you want to study (see the table below) with `git checkout <branch-name>`.
3. Let Gradle sync, select a device/emulator running API 26+, and press **Run**. Every branch builds independently; no additional setup is required beyond Gradle sync.

## Branch guide
Odd-numbered branches contain the guided exercises with TODOs, and the immediately following even-numbered branch contains the completed solution. Use them as before/after snapshots while following the workshop.

| Branch | Type | Focus and contents |
| --- | --- | --- |
| `main` | starter | Bare scaffold with TODO-marked `MainActivity`, empty `AdapterListBasic`, and placeholder `item_people_chat.xml`. Use this if you want the absolute blank slate before step 1. |
| `1-recyclerview` | exercise | Adds the XML row layout plus TODOs inside `AdapterListBasic` and `MainActivity` so you can wire up a simple `RecyclerView` backed by generated people data. |
| `2-recyclerview-sol` | solution | Implements the basic list: `RecyclerView` + `LinearLayoutManager`, a mutable `AdapterListBasic` derived from `RecyclerView.Adapter`, and a `FloatingActionButton` that inserts a random person at the top. |
| `3-list-adapter` | exercise | Starting point for migrating to `ListAdapter`. TODOs guide you to swap the adapter base class, introduce a `DiffUtil.ItemCallback`, and replace manual mutations with `submitList`. |
| `4-list-adapter-sol` | solution | Completes the migration to `ListAdapter<Person, ContactVH>`, stores contacts in `MutableList<Person>` inside `MainActivity`, calls `submitList`, and removes manual `notifyItem*` calls. |
| `5-advanced-binding` | exercise | Enables data binding (`buildFeatures { dataBinding true }`) and converts `item_people_chat.xml` to a `<layout>` file with a `person` variable. TODOs point to creating a binding adapter/extension to keep the adapter lean. |
| `6-advanced-binding-sol` | solution | Adds `BindingAdapters.kt` with a custom `@BindingAdapter("imageResource")` that reuses the `displayImageRound` extension, so the adapter simply binds the `person` variable and calls `executePendingBindings()`. |
| `7-multi-item-view-types` | exercise | Introduces TODOs to support section headers: create a sealed `ListItem`, a header layout, multiple `ViewHolder` types, and a helper that groups contacts alphabetically before submitting the list. |
| `8-multi-item-view-types-sol` | solution | Implements the sealed `ListItem` hierarchy, builds sorted header + row collections, inflates either `ItemPeopleHeaderBinding` or `ItemPeopleChatBinding`, and differentiates items via a custom `DiffUtil`. |
| `9-item-touch-helper` | exercise | Sets the stage for swipe-to-delete. A TODO block inside `MainActivity` explains how to plug an `ItemTouchHelper.SimpleCallback` that only acts on `ListItem.PersonRow` entries. |
| `10-item-touch-helper-sol` | solution | Completes swipe-to-delete with `ItemTouchHelper`, removes the swiped person from the backing list, and draws a custom red background with a delete icon while the row is being swiped. |

Feel free to cherry-pick ideas between branches—for example, you can study the solution branches and back-port specific techniques (DiffUtil patterns, binding adapters, multi-view-type handling, custom swipe art) into your own RecyclerView implementations.
