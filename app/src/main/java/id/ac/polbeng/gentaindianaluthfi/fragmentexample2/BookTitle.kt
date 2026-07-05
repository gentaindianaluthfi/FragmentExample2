package id.ac.polbeng.gentaindianaluthfi.fragmentexample2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.ac.polbeng.gentaindianaluthfi.fragmentexample2.databinding.BookTitlesBinding

interface Coordinator {
    fun onBookChanged(index: Int)
}

class BookTitle : Fragment(), View.OnClickListener {

    // 1. Deklarasikan variabel binding
    private var _binding: BookTitlesBinding? = null
    private val binding get() = _binding!!

    // 2. Override onCreateView untuk meng-inflate layout menggunakan View Binding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BookTitlesBinding.inflate(inflater, container, false)
        return binding.root
    }

    // 3. Override onViewCreated untuk memasangkan Click Listener ke tombol-tombol
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Daftarkan semua tombol ke onClickListener kelas ini
        binding.learnAp.setOnClickListener(this)
        binding.learnApWithKotlin.setOnClickListener(this)
        binding.minimumAp.setOnClickListener(this)
    }

    // 4. Fungsi onClick untuk mendeteksi tombol mana yang ditekan
    override fun onClick(v: View) {
        var index = 0
        when(v.id) {
            binding.learnAp.id -> {
                index = 0
            }
            binding.learnApWithKotlin.id -> {
                index = 1
            }
            binding.minimumAp.id -> {
                index = 2
            }
        }

        val activity = activity
        if (activity is Coordinator) {
            activity.onBookChanged(index)
        }
    }

    // 5. Bersihkan binding saat view dihancurkan untuk menghindari memory leak
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}