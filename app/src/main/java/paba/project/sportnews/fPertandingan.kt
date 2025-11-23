package paba.project.sportnews

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [fPertandingan.newInstance] factory method to
 * create an instance of this fragment.
 */
class fPertandingan : Fragment() {
    private lateinit var auth: FirebaseAuth
    lateinit var userID: String

    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    var listPertandingan: ArrayList<pertandingan> = arrayListOf()
    private lateinit var _rvAsetPertandingan: RecyclerView
    val db = Firebase.firestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_f_pertandingan, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        var _btnAddPertandingan: FloatingActionButton = view.findViewById(R.id.fabPertandinganBtn)

        auth = Firebase.auth
        userID = auth.currentUser!!.uid
        var docRef = db.collection("users").document(userID)
        docRef.get().addOnSuccessListener {
            var hasil = it.getString("status").toString()
            if(hasil == "admin"){
                _btnAddPertandingan.visibility = View.VISIBLE
            }
            else if (hasil == "user"){
                _btnAddPertandingan.visibility = View.GONE
            }
        }

        _btnAddPertandingan.setOnClickListener {
            startActivity(Intent(requireActivity()as MainActivity,addPertandingan::class.java))
        }


        _rvAsetPertandingan = view.findViewById(R.id.rvPertandingan)

    }

    fun addDataToList() {
        db.collection("tbPertandingan")
            .get()
            .addOnSuccessListener { result ->
                listPertandingan.clear()
                for (document in result) {
                    val hasil = pertandingan(
                        document.data.get("idPertandingan").toString(),
                        document.data.get("kategori").toString(),
                        document.data.get("namateam1").toString(),
                        document.data.get("namateam2").toString(),
                        document.data.get("scoreteam1").toString(),
                        document.data.get("scoreteam2").toString(),
                        document.data.get("tanggal").toString()
                    )
                    listPertandingan.add(hasil)
                }
                _rvAsetPertandingan.adapter?.notifyDataSetChanged()
            }
    }

    fun showData() {
        _rvAsetPertandingan.layoutManager = LinearLayoutManager(super.requireActivity() as MainActivity)
        val adapterN = adapterPertandingan(listPertandingan)
        _rvAsetPertandingan.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterPertandingan.OnItemClickCallback{
            override fun onItemClicked(data: pertandingan) {

                val dialog = AlertDialog.Builder(requireActivity()as MainActivity)
                dialog.setTitle("Konfirmasi Hapus")
                dialog.setMessage("Apakah Anda yakin ingin menghapus data ini?")

                dialog.setPositiveButton("HAPUS") { _, _ ->
                    val docRef = db.collection("tbPertandingan").document(data.idPertandingan.toString())
                    docRef.delete()
                        .addOnSuccessListener {
                            Toast.makeText(requireActivity()as MainActivity,"Data Pertandingan Telah Dihapus",Toast.LENGTH_LONG).show()
                        }.addOnFailureListener { e ->
                            Log.w("SportzNewz", "Error deleting document", e)
                        }
                }
                dialog.setNegativeButton("BATAL") { dialog, _ ->
                    dialog.dismiss()
                }
                dialog.show()
                _rvAsetPertandingan.adapter?.notifyDataSetChanged()
            }
        })
    }

    override fun onStart() {
        super.onStart()
        addDataToList()
        showData()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment fPertandingan.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            fPertandingan().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}