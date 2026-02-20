package com.example.furniturestore.presentation.onboarding.ui

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Window
import com.example.furniturestore.databinding.DialogRetryBinding

class ErrorRetryDialog(
    context: Context,
    private val onRetry: () -> Unit
) : Dialog(context) {

    private lateinit var binding: DialogRetryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        super.onCreate(savedInstanceState)

        binding = DialogRetryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setCancelable(false)

        binding.retryButton.setOnClickListener {
            dismiss()
            onRetry()
        }
    }
}
