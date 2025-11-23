package paba.project.sportnews

import android.app.AlertDialog
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.core.view.marginBottom
import androidx.core.view.marginTop
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

class adapterPertandingan (
    private val listPertandingan:ArrayList<pertandingan>
):RecyclerView.Adapter<adapterPertandingan.ListViewHolder>() {
    val db = Firebase.firestore
    private lateinit var auth: FirebaseAuth
    lateinit var userID: String

    private lateinit var onItemClickCallback: OnItemClickCallback

    inner class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var _tvKategori: TextView = itemView.findViewById(R.id.tvcategori)
        var _tvTeam1: TextView = itemView.findViewById(R.id.tvTeam1)
        var _tvTeam2: TextView = itemView.findViewById(R.id.tvTeam2)
        var _tvScore1: TextView = itemView.findViewById(R.id.tvScore1)
        var _tvScore2: TextView = itemView.findViewById(R.id.tvScore2)
        var _tvTanggal: TextView = itemView.findViewById(R.id.tvTanggal)
        var _imgPertandingan: ImageButton = itemView.findViewById(R.id.imgEditPertandingan)
        var _imgBtnDelete: ImageButton = itemView.findViewById(R.id.imgBtnDelete)
        var _viewitempertandingan:View = itemView.findViewById(R.id.viewitempertandingan)

    }

    interface OnItemClickCallback {
        fun onItemClicked(data: pertandingan)
    }

    fun setOnItemClickCallback(onItemClickCallback: adapterPertandingan.OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View =
            LayoutInflater.from(parent.context).inflate(R.layout.itempertandingan, parent, false)
        return ListViewHolder(view)

    }

    override fun getItemCount(): Int {
        return listPertandingan.size

    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        var asetPertandingan = listPertandingan[position]

        auth = Firebase.auth
        userID = auth.currentUser!!.uid
        holder._imgBtnDelete.visibility = View.GONE
        holder._imgPertandingan.visibility = View.GONE
        holder._viewitempertandingan.visibility = View.GONE
        var docRef = db.collection("users").document(userID)
        docRef.get().addOnSuccessListener {
            var hasil = it.getString("status").toString()
            if(hasil == "admin"){
                holder._imgBtnDelete.visibility = View.VISIBLE
                holder._imgPertandingan.visibility = View.VISIBLE
                holder._viewitempertandingan.visibility = View.VISIBLE
            }
            else if (hasil == "user"){
                holder._imgBtnDelete.visibility = View.GONE
                holder._imgPertandingan.visibility = View.GONE
                holder._viewitempertandingan.visibility = View.GONE
            }
        }


        holder._tvKategori.setText(asetPertandingan.kategori)
        holder._tvTeam1.setText(asetPertandingan.namateam1)
        holder._tvTeam2.setText(asetPertandingan.namateam2)
        holder._tvScore1.setText(asetPertandingan.scoreteam1)
        holder._tvScore2.setText(asetPertandingan.scoreteam2)
        holder._tvTanggal.setText(asetPertandingan.tanggal)

        holder._imgPertandingan.setOnClickListener {
            val dialog = AlertDialog.Builder(it.context)
            val inflater = LayoutInflater.from(it.context)
            val dialogView = inflater.inflate(R.layout.activity_edit_pertandingan, null)
            dialog.setView(dialogView)
            dialog.setCancelable(true)

            val editNamaTeam1 = dialogView.findViewById<EditText>(R.id.etteam1Edit)
            val editNamaTeam2 = dialogView.findViewById<EditText>(R.id.etTeam2Edit)
            val editScoreTeam1 = dialogView.findViewById<EditText>(R.id.etScore1Edit)
            val editScoreTeam2 = dialogView.findViewById<EditText>(R.id.etScore2Edit)
            val editTanggal = dialogView.findViewById<EditText>(R.id.etTanggalEdit)

            editNamaTeam1.setText(asetPertandingan.namateam1)
            editNamaTeam2.setText(asetPertandingan.namateam2)
            editScoreTeam1.setText(asetPertandingan.scoreteam1)
            editScoreTeam2.setText(asetPertandingan.scoreteam2)
            editTanggal.setText(asetPertandingan.tanggal)

            dialog.setPositiveButton("SAVE") { _, _ ->

                val docRef = db.collection("tbPertandingan").document(asetPertandingan.idPertandingan!!)

                val updates = hashMapOf<String, Any>(
                    "namateam1" to editNamaTeam1.text.toString(),
                    "namateam2" to editNamaTeam2.text.toString(),
                    "scoreteam1" to editScoreTeam1.text.toString(),
                    "scoreteam2" to editScoreTeam2.text.toString(),
                    "tanggal" to editTanggal.text.toString()
                )
                docRef.update(updates)
                    .addOnSuccessListener {
                        Log.d("SportzNewz", "Document successfully updated!")
                        asetPertandingan.namateam1 = editNamaTeam1.text.toString()
                        asetPertandingan.namateam2 = editNamaTeam2.text.toString()
                        asetPertandingan.scoreteam1 = editScoreTeam1.text.toString()
                        asetPertandingan.scoreteam2 = editScoreTeam2.text.toString()
                        asetPertandingan.tanggal = editTanggal.text.toString()
                        notifyDataSetChanged()
                    }.addOnFailureListener { e ->
                        Log.w("SportzNewz", "Error updating document", e)
                    }

            }
            dialog.setNegativeButton("CANCEL") { dialog, _ ->
                dialog.dismiss()
            }
            dialog.show()
        }
        holder._imgBtnDelete.setOnClickListener {
            onItemClickCallback.onItemClicked(listPertandingan[position])
        }

//        holder._imgBtnDelete.setOnClickListener {
//            val dialog = AlertDialog.Builder(it.context)
//            dialog.setCancelable(true)
//            dialog.setTitle("Konfirmasi Hapus")
//            dialog.setMessage("Apakah Anda yakin ingin menghapus data ini?")
//
//            dialog.setPositiveButton("HAPUS") { _, _ ->
//                val docRef = db.collection("tbPertandingan").document(asetPertandingan.idPertandingan!!)
//                docRef.delete()
//                    .addOnSuccessListener {
//                        Log.d("SportzNewz", "Document successfully deleted!")
//                        notifyDataSetChanged()
//                    }.addOnFailureListener { e ->
//                        Log.w("SportzNewz", "Error deleting document", e)
//                    }
//            }
//            dialog.setNegativeButton("BATAL") { dialog, _ ->
//                dialog.dismiss()
//            }
//            dialog.show()
//        }

    }
}
