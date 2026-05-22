package com.mahasiswa.fragmentapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mahasiswa.fragmentapp.AdapterList
import com.mahasiswa.fragmentapp.ItemList
import com.mahasiswa.fragmentapp.R

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val recyclerView: RecyclerView = view.findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.setHasFixedSize(true)

        val itemList = listOf(
            ItemList("Indonesia Merdeka", "Indonesia Merdeka Tahun 1945", R.drawable.img_indonesia),
            ItemList("UTB Bandung", "Universitas Teknologi Bandung berdiri di Bandung", R.drawable.img_utb),
            ItemList("Lebaran 2025", "1 Syawal tahun ini jatuh pada bulan Maret 2025", R.drawable.img_lebaran),
            ItemList("Bandung Lautan Api", "Peristiwa heroik rakyat Bandung pada tahun 1946", R.drawable.img_bandung),
            ItemList("Sumpah Pemuda", "Ikrar pemuda Indonesia pada 28 Oktober 1928", R.drawable.img_sumpah)
        )

        val adapter = AdapterList(itemList)
        recyclerView.adapter = adapter

        return view
    }
}