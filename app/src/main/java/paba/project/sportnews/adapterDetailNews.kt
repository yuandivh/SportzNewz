package paba.project.sportnews

import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class adapterDetailNews (
    private val listDetailNews:ArrayList<News>
): RecyclerView.Adapter<adapterDetailNews.ListViewHolder>(){


    private lateinit var auth: FirebaseAuth
    lateinit var userID: String
    val db = Firebase.firestore

    private lateinit var onItemClickCallback: OnItemClickCallback

    inner class ListViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        var _tvJudul: TextView = itemView.findViewById(R.id.tvdetailnews_Judul)
        var _tvIsiBerita: TextView = itemView.findViewById(R.id.tvdetailnews_isiberita)
        var _ibEdit:ImageButton = itemView.findViewById(R.id.ibeditdetailnews)
        var _ibDelete:ImageButton = itemView.findViewById(R.id.ibdeletedetailnews)

    }

    interface OnItemClickCallback{
        fun onItemClicked(data:News)
        fun deleteNews(data:News)
    }

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback){
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.itemdetailnews,parent,false)
        return ListViewHolder(view)
    }

    override fun getItemCount(): Int {
        return listDetailNews.size
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        var asetDetailNews = listDetailNews[position]

        auth = Firebase.auth
        userID = auth.currentUser!!.uid
        holder._ibEdit.visibility = View.GONE
        holder._ibDelete.visibility = View.GONE
        var docRef = db.collection("users").document(userID)
        docRef.get().addOnSuccessListener {
            var hasil = it.getString("status").toString()
            if(hasil == "admin"){
                holder._ibEdit.visibility = View.VISIBLE
                holder._ibDelete.visibility = View.VISIBLE
            }
            else if (hasil == "user"){
                holder._ibEdit.visibility = View.GONE
                holder._ibDelete.visibility = View.GONE
            }
        }


        holder._tvJudul.setText(asetDetailNews.judul)
        holder._tvIsiBerita.setText(asetDetailNews.isiBerita)

        holder._ibEdit.setOnClickListener {
            onItemClickCallback.onItemClicked(listDetailNews[position])
        }
        holder._ibDelete.setOnClickListener {
            onItemClickCallback.deleteNews(listDetailNews[position])
        }
    }

}