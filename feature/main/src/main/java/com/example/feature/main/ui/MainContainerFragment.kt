package com.example.feature.main.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.feature.main.R
import com.example.feature.main.databinding.FragmentMainContainerBinding

class MainContainerFragment : Fragment() {

    private var _binding: FragmentMainContainerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentMainContainerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.menuFavorites -> FavoritesFragment()
                R.id.menuAccount -> AccountFragment()
                else -> CoursesFragment()
            }
            childFragmentManager.commit {
                replace(binding.contentContainer.id, fragment)
            }
            true
        }

        if (savedInstanceState == null) {
            binding.bottomNavigation.selectedItemId = R.id.menuHome
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
