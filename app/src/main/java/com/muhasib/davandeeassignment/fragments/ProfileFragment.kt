package com.muhasib.davandeeassignment.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.muhasib.davandeeassignment.HomeActivity
import com.muhasib.davandeeassignment.R
import com.muhasib.davandeeassignment.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private lateinit var binding : FragmentProfileBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding = FragmentProfileBinding.inflate(inflater, container, false)

        binding.editProfileBtn.setOnClickListener { navigateToEditProfileFragment() }
        return binding.root
    }
    private fun navigateToEditProfileFragment(){

        (activity as? HomeActivity)?.binding?.bottomNavigationCard?.visibility = View.GONE
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, EditProfileFragment())
            .addToBackStack(null)
            .commit()

    }

}