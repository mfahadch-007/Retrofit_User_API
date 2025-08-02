package com.example.retrofit_user_api

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.liveData
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)

        val usersService: UsersService = RetrofitInstance.getRetrofitInstance().create(UsersService::class.java)

        val responseLiveData: LiveData<Response<UsersList>> = liveData {
//            val usersResponse = usersService.getAllUsers()
            val getSpecificUser = usersService.getSpecificUser("Taylor")
            emit(getSpecificUser)
        }

        responseLiveData.observe(this@MainActivity, Observer {

            val usersList = it.body()?.listIterator()

            if (usersList != null){
                while (usersList.hasNext()){

                    val userItem = usersList.next()

                    resultTextView.append("User: " + userItem.firstName + " " + userItem.lastName  + " \n")

                }
            }

        })

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}