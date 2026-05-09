package com.example.kocaelisporapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Maç Veri Modeli
data class Match(val home: String, val away: String)

class FixtureFragment : Fragment(R.layout.fragment_fixture) {

    private lateinit var progressBar: ProgressBar
    private lateinit var rvFixture: RecyclerView

    // Senin istediğin kadro
    private val squadList = "Serhat, Ahmet, Dijksteel, Smolcic, Haidara, Jo, Keita, Show, Rivas, Tayfur, Agyei."

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        progressBar = view.findViewById(R.id.progressBar)
        rvFixture = view.findViewById(R.id.rv_fixture)
        rvFixture.layoutManager = LinearLayoutManager(requireContext())

        fetchMatches()
    }

    private fun fetchMatches() {
        lifecycleScope.launch {
            progressBar.visibility = View.VISIBLE
            rvFixture.visibility = View.GONE

            delay(1200) // API yüklenme simülasyonu

            // İSTEDİĞİN MAÇ LİSTESİ
            val matchList = listOf(
                Match("Gençlerbirliği", "Kocaelispor"),
                Match("Kocaelispor", "Kasımpaşa"),
                Match("Karagümrük", "Kocaelispor"),
                Match("Kocaelispor", "Antalyaspor")
            )

            rvFixture.adapter = MatchAdapter(matchList)
            progressBar.visibility = View.GONE
            rvFixture.visibility = View.VISIBLE
        }
    }

    // LİSTELEME ADAPTER'I (İÇ SINIF)
    inner class MatchAdapter(private val matches: List<Match>) : RecyclerView.Adapter<MatchAdapter.ViewHolder>() {

        inner class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
            val tvHome: TextView = v.findViewById(R.id.tv_home_team)
            val tvAway: TextView = v.findViewById(R.id.tv_away_team)
            val btnSquad: Button = v.findViewById(R.id.btn_item_squad)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val v = LayoutInflater.from(parent.context).inflate(R.layout.item_match, parent, false)
            return ViewHolder(v)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val m = matches[position]
            holder.tvHome.text = m.home
            holder.tvAway.text = m.away

            holder.btnSquad.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle("Maç Kadrosu")
                    .setMessage(squadList)
                    .setPositiveButton("Tamam", null)
                    .show()
            }
        }

        override fun getItemCount() = matches.size
    }
}