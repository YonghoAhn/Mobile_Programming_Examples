package com.example.ex14_2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val client = OkHttpClient()
    private val apiKey = "API Key"
    private val city = "Seoul"
    lateinit var textViewWeather: TextView
    lateinit var buttonFetch : Button
    lateinit var editTextCity : EditText
    lateinit var imageViewWeatherIcon : ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        buttonFetch = findViewById(R.id.buttonFetch)
        textViewWeather= findViewById(R.id.textViewWeather)
        editTextCity= findViewById(R.id.editTextCity)
        imageViewWeatherIcon = findViewById(R.id.imageViewWeatherIcon)
        //버튼 클릭 시 날씨 정보를 요청
        buttonFetch.setOnClickListener {
            val city = editTextCity.text.toString().trim()
            if (city.isNotEmpty()) {
                fetchWeather(city)
            } else {
                textViewWeather.text = "도시 이름을 입력하세요."
            }
        }
    }
    //날씨 정보를 API에서 가져오기
    private fun fetchWeather(city: String) {
        if (apiKey == "API Key" || apiKey.isBlank()) {
            textViewWeather.text = "OpenWeatherMap API 키를 설정하세요."
            return
        }
        //OpenWeatherMap API의 URL 구성
        val url = "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$apiKey&units=metric"
        val request = Request.Builder().url(url).build()        //HTTP 요청 객체 생성
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                runOnUiThread {
                    textViewWeather.text = "날씨 정보를 가져오는 데 실패했습니다."
                }
            }
            override fun onResponse(call: Call, response: Response) {
                if (!response.isSuccessful) {
                    runOnUiThread {
                        textViewWeather.text = "도시 정보를 찾을 수 없습니다."
                        imageViewWeatherIcon.setImageDrawable(null)
                    }
                    return
                }
                //응답 데이터가 성공적이면 JSON 파싱
                response.body?.string()?.let {
                    val json = JSONObject(it)
                    val temp = json.getJSONObject("main").getDouble("temp")
                    val weather = json.getJSONArray("weather").getJSONObject(0)
                    val description = weather.getString("description")
                    val iconCode = weather.getString("icon")
                    val iconUrl = "https://openweathermap.org/img/wn/${iconCode}@2x.png"
                    val currentTime = SimpleDateFormat(
                        "yyyy-MM-dd HH:mm",
                        Locale.getDefault()
                    ).format(Date())
                    runOnUiThread {
                        textViewWeather.text = """
       $city 현재 온도: $temp°C
       날씨: $description
                            조회 시각: $currentTime
                            """.trimIndent()
                        Glide.with(this@MainActivity)
                            .load(iconUrl)
                            .into(imageViewWeatherIcon)
                    }
                }
            }
        })
    }
}
