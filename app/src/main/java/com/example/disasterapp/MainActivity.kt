package com.example.disasterapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.disasterapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //set binding
        binding = ActivityMainBinding.inflate(layoutInflater)

        //gunakkkan binding root
        setContentView(binding.root)

        //panggil fungsi untuk generate dummy data
        var disaster = generateDummy()

        //init adapter
        val adapterDisaster = DisasterAdapter(generateDummy()) { disaster ->
            Toast.makeText(this@MainActivity, "You clicked on ${disaster.name}", Toast.LENGTH_SHORT).show()
        }

        //jika binding sudah terassign
        with(receiver = binding){
            //assign adapter ke view
//            rvDisaster.apply {
//                adapter = adapterDisaster
//                layoutManager = LinearLayoutManager(this@MainActivity)
//            }
            rvDisaster.apply{
                adapter = adapterDisaster
                layoutManager = GridLayoutManager(this@MainActivity, 3)

            }
        }
    }
    //create function untuk generate dummy data
    fun generateDummy(): List<Disaster>{
        return listOf(
            Disaster(name = "Banjir", type = "Alam", location = "Jakarta"),
            Disaster(name = "Tsunami", type = "Alam", location = "Aceh"),
            Disaster(name = "Kecelakaan Kereta", type = "Kecelakaan", location = "Bandung"),
            Disaster(name = "Gunung Api", type = "Alam", location = "Bali"),
            Disaster(name = "Angin Kencang", type = "Alam", location = "NTT"),
            Disaster(name = "Kebakaran", type = "Alam", location = "Makassar"),
            Disaster(name = "Banjir", type = "Alam", location = "Jakarta"),
            Disaster(name = "Tsunami", type = "Alam", location = "Aceh"),
            Disaster(name = "Kecelakaan Kereta", type = "Kecelakaan", location = "Bandung"),
            Disaster(name = "Gunung Api", type = "Alam", location = "Bali"),
            Disaster(name = "Angin Kencang", type = "Alam", location = "NTT"),
            Disaster(name = "Kebakaran", type = "Alam", location = "Makassar"),
            Disaster(name = "Banjir", type = "Alam", location = "Jakarta"),
            Disaster(name = "Tsunami", type = "Alam", location = "Aceh"),
            Disaster(name = "Kecelakaan Kereta", type = "Kecelakaan", location = "Bandung"),
            Disaster(name = "Gunung Api", type = "Alam", location = "Bali"),
            Disaster(name = "Angin Kencang", type = "Alam", location = "NTT"),
            Disaster(name = "Kebakaran", type = "Alam", location = "Makassar"),
        )
    }

}