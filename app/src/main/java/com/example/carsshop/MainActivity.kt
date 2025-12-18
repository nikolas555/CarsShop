package com.example.carsshop

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CarsAdapter
    private val carsList = mutableListOf<Car>()

    private val databaseRef = FirebaseDatabase.getInstance().getReference("CARS")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = CarsAdapter(carsList) { car ->
            showCarsToast(car)
        }
        recyclerView.adapter = adapter

        loadCars()
    }

    private fun loadCars() {
        databaseRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                carsList.clear()
                if (snapshot.exists()) {
                    for (carSnapshot in snapshot.children) {
                        val car = carSnapshot.getValue(Car::class.java)
                        car?.let { 
                            carsList.add(it)
                            Log.d("MainActivity", "Car loaded: ${it.brand}")
                        }
                    }
                } else {
                    Log.d("MainActivity", "No data found in Firebase at 'cars' node")
                }
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("MainActivity", "Database error: ${error.message}")
                Toast.makeText(this@MainActivity, "Error: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun addDummyData() {
        carsList.add(Car("Toyota", "https://example.com/toyota.jpg", "Camry", 25000.0, 2022))
        carsList.add(Car("Honda", "https://example.com/honda.jpg", "Civic", 22000.0, 2023))
        adapter.notifyDataSetChanged()
    }

    private fun showCarsToast(car: Car) {
        Toast.makeText(this, "${car.brand} ${car.model}", Toast.LENGTH_SHORT).show()
    }
}
