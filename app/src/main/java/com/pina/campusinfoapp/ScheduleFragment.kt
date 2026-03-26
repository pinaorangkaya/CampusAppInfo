package com.pina.campusinfoapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.pina.campusinfoapp.databinding.FragmentScheduleBinding

class ScheduleFragment : Fragment() {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ScheduleAdapter()
        binding.rvSchedule.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSchedule.adapter = adapter

        val scheduleData = listOf(
            ScheduleItem.Header("Senin"),
            ScheduleItem.Content(1, "Algoritma & Struktur Data", "08:00 - 10:30"),
            ScheduleItem.Content(2, "Matematika Diskrit", "11:00 - 13:30"),
            ScheduleItem.Header("Selasa"),
            ScheduleItem.Content(3, "Pemrograman Android", "13:00 - 15:30"),
            ScheduleItem.Header("Rabu"),
            ScheduleItem.Content(4, "Jaringan Komputer", "10:00 - 12:30"),
            ScheduleItem.Content(5, "Basis Data", "14:00 - 16:30")
        )

        adapter.submitList(scheduleData)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
