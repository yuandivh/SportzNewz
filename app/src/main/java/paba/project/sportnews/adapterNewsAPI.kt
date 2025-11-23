package paba.project.sportnews

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import paba.project.sportnews.apiNews.ArticlesItem

class adapterNewsAPI(
    private val listener: (ArticlesItem) -> Unit
) : RecyclerView.Adapter<adapterNewsAPI.ListViewHolder>() {

    private var news = listOf<ArticlesItem>()


    fun setNews(news: List<ArticlesItem>) {
        this.news = news
        notifyDataSetChanged()
    }

    inner class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var _tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        var _ivNews:ImageView = itemView.findViewById(R.id.ivNewsAPI)

        fun bind(news: ArticlesItem) {
            _tvTitle.setText(news.title)
            
            Glide.with(_ivNews)
                .load(news.urlToImage)
                .apply(RequestOptions().dontTransform().placeholder(R.drawable.loading_progress))
                .into(_ivNews)

            itemView.setOnClickListener {
                listener(news)
            }
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View =
            LayoutInflater.from(parent.context).inflate(R.layout.itemnewsapi, parent, false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int {
        return news.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        holder.bind(news[position])
    }


}