package gal.uvigo.recyclerviewdemo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initRecyclerView();
    }

    private fun initRecyclerView() {
        // TODO 06: Prepare the data source

        // TODO 07: Get a reference to the RecyclerView in the layout

        // TODO 08: Create a LayoutManager and plug it into RecyclerView

        // TODO 09: Create a new adapter class: AdapterListBasic class

        // TODO 19: Instantiate the adapter (pass its data source) and plug the new instance into the RecyclerView.
    }
}