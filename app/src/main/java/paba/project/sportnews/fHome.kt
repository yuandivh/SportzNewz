package paba.project.sportnews

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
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
 * Use the [fHome.newInstance] factory method to
 * create an instance of this fragment.
 */
class fHome : Fragment() {
    private lateinit var _rvAsetNews: RecyclerView
    var listNews: ArrayList<News> = arrayListOf()
    val db = Firebase.firestore
    private lateinit var auth: FirebaseAuth
    lateinit var userID: String
    private lateinit var _fabAddBtn:FloatingActionButton


    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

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
        return inflater.inflate(R.layout.fragment_f_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _fabAddBtn = view.findViewById(R.id.btnAddFAB)
        _fabAddBtn.visibility = View.GONE
        auth = Firebase.auth
        userID = auth.currentUser!!.uid
        var docRef = db.collection("users").document(userID)
        docRef.get().addOnSuccessListener {
            var hasil = it.getString("status").toString()
            if(hasil == "admin"){
                _fabAddBtn.visibility = View.VISIBLE
            }
            else if (hasil == "user"){
                _fabAddBtn.visibility = View.GONE
            }
        }





        var _btnBasketballArticle:Button = view.findViewById(R.id.btnToArticleBasketball)
        _btnBasketballArticle.setOnClickListener {
            startActivity(Intent(requireActivity() as MainActivity,articleBasketball::class.java))
        }

        var _btnTennisArticle:Button = view.findViewById(R.id.btnToArticleTennis)
        _btnTennisArticle.setOnClickListener {
            startActivity(Intent(requireActivity() as MainActivity,articleTennis::class.java))
        }

        var _btnSoccerArticle:Button = view.findViewById(R.id.btnToArticleSoccer)
        _btnSoccerArticle.setOnClickListener {
            startActivity(Intent(requireActivity() as MainActivity,articleSoccer::class.java))
        }

        var _btnBadmintonArticle:Button = view.findViewById(R.id.btnToArticleBadminton)
        _btnBadmintonArticle.setOnClickListener {
            startActivity(Intent(requireActivity() as MainActivity,articleBadminton::class.java))
        }

        _fabAddBtn.setOnClickListener {
            startActivity(Intent(requireActivity() as MainActivity,addNews::class.java))
        }

        _rvAsetNews = view.findViewById(R.id.rvNews)
        showData()
    }

    fun addDataToList() {
            db.collection("tbNews")
                .get()
                .addOnSuccessListener { result ->
                    listNews.clear()
                    for (document in result) {
                        val hasil = News(
                            document.data.get("idBerita").toString(),
                            document.data.get("judul").toString(),
                            document.data.get("isiBerita").toString(),
                            document.data.get("kategori").toString()
                        )
                        listNews.add(hasil)
                    }
                    _rvAsetNews.adapter?.notifyDataSetChanged()
                }
    }

    fun showData() {
        _rvAsetNews.layoutManager = LinearLayoutManager(super.requireActivity() as MainActivity)
        val adapterN = adapterNews(listNews)
        _rvAsetNews.adapter = adapterN

        adapterN.setOnItemClickCallback(object : adapterNews.OnItemClickCallback {
            override fun onItemClicked(data: News) {
                val intent = Intent(requireActivity() as MainActivity, detailNews::class.java)
                intent.putExtra("kirimIsiBerita", data)
                startActivity(intent)
            }
        })
    }

    override fun onStart() {
        super.onStart()
        addDataToList()
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment fHome.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            fHome().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}