package paba.project.sportnews.apiNews

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface apiNewsService {
    @GET("top-headlines?country=us&apiKey=78b321067a664802aab540b54224c86c&category=sports")
    fun getNews(
    ): Call<DcResponseNews>
}