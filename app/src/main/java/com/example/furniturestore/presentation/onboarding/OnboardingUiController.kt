package com.example.furniturestore.presentation.onboarding

import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.furniturestore.R
import com.example.furniturestore.domain.model.OnboardingItem
import com.example.furniturestore.presentation.onboarding.adapter.OnboardingPagerAdapter
import kotlinx.coroutines.*

class OnboardingUiController(
    private val context: Context,
    private val viewPager: ViewPager2,
    private val dotsContainer: LinearLayout,
    private val title: TextView,
    private val subtitle: TextView,
    private val price: TextView
) {

    private var autoScrollJob: Job? = null
    private var resumeJob: Job? = null

    fun bind(adapter: OnboardingPagerAdapter, items: List<OnboardingItem>) {
        viewPager.adapter = adapter

        setupDots(items.size)
        updateDots(0)
        updateCard(items.first())

        viewPager.registerOnPageChangeCallback(
            object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    updateDots(position)
                    updateCard(items[position])
                }
            }
        )

        viewPager.getChildAt(0).setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN,
                MotionEvent.ACTION_MOVE -> pause()

                MotionEvent.ACTION_UP -> {
                    resumeWithDelay(items.size)
                    v.performClick()
                }
            }
            false
        }

        startAutoScroll(items.size)
    }

    private fun updateCard(item: OnboardingItem) {
        title.text = item.title
        subtitle.text = item.subtitle
        price.text = item.price
    }

    private fun setupDots(count: Int) {
        dotsContainer.removeAllViews()
        repeat(count) {
            dotsContainer.addView(
                View(context).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        15.dp(),
                        15.dp()
                    ).apply { marginEnd = 8.dp() }

                    background = ContextCompat.getDrawable(
                        context,
                        R.drawable.shape_dot_inactive
                    )
                }
            )
        }
    }

    private fun updateDots(active: Int) {
        for (i in 0 until dotsContainer.childCount) {
            dotsContainer.getChildAt(i).background =
                ContextCompat.getDrawable(
                    context,
                    if (i == active)
                        R.drawable.shape_dot_active
                    else
                        R.drawable.shape_dot_inactive
                )
        }
    }

    private fun startAutoScroll(total: Int) {
        autoScrollJob?.cancel()
        autoScrollJob = CoroutineScope(Dispatchers.Main).launch {
            while (isActive) {
                delay(3000)
                viewPager.setCurrentItem(
                    (viewPager.currentItem + 1) % total,
                    true
                )
            }
        }
    }

    private fun pause() {
        autoScrollJob?.cancel()
        resumeJob?.cancel()
    }

    private fun resumeWithDelay(total: Int) {
        resumeJob?.cancel()
        resumeJob = CoroutineScope(Dispatchers.Main).launch {
            delay(5000)
            startAutoScroll(total)
        }
    }

    fun clear() {
        autoScrollJob?.cancel()
        resumeJob?.cancel()
    }

    private fun Int.dp(): Int =
        (this * context.resources.displayMetrics.density).toInt()
}
