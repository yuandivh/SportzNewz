package paba.project.sportnews

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView

class adapterNews (
    private val listNews:ArrayList<News>
):RecyclerView.Adapter<adapterNews.ListViewHolder>(){

    private lateinit var onItemClickCallback: OnItemClickCallback

    inner class ListViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){
        var _tvJudul:TextView = itemView.findViewById(R.id.judulDiHome)
        var _tvKategori:TextView = itemView.findViewById(R.id.tvKategori)
        var _constraintLayout:ConstraintLayout = itemView.findViewById(R.id.clItemNews)
    }

    interface OnItemClickCallback{
        fun onItemClicked(data:News)
    }

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback){
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.itemnews,parent,false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listNews.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        var asetNews = listNews[position]

        holder._tvJudul.setText(asetNews.judul)
        holder._tvKategori.setText(asetNews.kategori)
        holder._constraintLayout.setOnClickListener {
            onItemClickCallback.onItemClicked(listNews[position])
        }
    }

}