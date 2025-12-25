package com.example.retrofitglide

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


import com.example.retrofitglide.api.ApiConfig
import com.example.retrofitglide.user.UserAdapter
import com.example.retrofitglide.user.UserResponse

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.rvUsers)
        progressBar = findViewById(R.id.progressBar)


        recyclerView.layoutManager = LinearLayoutManager(this)


        getDataFromApi()
    }

    private fun getDataFromApi() {
        progressBar.visibility = View.VISIBLE

        val client = ApiConfig.getApiService().getListUsers()

        client.enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {

                progressBar.visibility = View.GONE

                if (response.isSuccessful) {
                    val listUser = response.body()?.data
                    if (listUser != null) {


                        adapter = UserAdapter(listUser) { user ->
                            // [SOAL MANDIRI] Intent ke DetailActivity [cite: 127-128]
                            val intent = Intent(this@MainActivity, DetailActivity::class.java)
                            intent.putExtra("EXTRA_NAME", "${user.first_name} ${user.last_name}")
                            intent.putExtra("EXTRA_IMAGE", user.avatar)
                            startActivity(intent)
                        }

                        recyclerView.adapter = adapter
                    }
                } else {
                    Log.e("Main", "onResponse: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {

                progressBar.visibility = View.GONE
                Log.e("Main", "onFailure: ${t.message}")
                Toast.makeText(this@MainActivity, "Gagal koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}