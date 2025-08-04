package com.muhasib.davandeeassignment.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.muhasib.davandeeassignment.R
import com.muhasib.davandeeassignment.databinding.FragmentOnBoardingBinding


class onBoardingFragment : Fragment() {


    private lateinit var binding : FragmentOnBoardingBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        binding = FragmentOnBoardingBinding.inflate(inflater, container, false)

        binding.getStartedButton.setOnClickListener {
            findNavController().navigate(R.id.action_onBoarding_to_login)
        }
        return binding.root
    }


}