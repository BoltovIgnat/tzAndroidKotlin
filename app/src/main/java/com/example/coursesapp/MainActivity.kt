package com.example.coursesapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.coursesapp.databinding.ActivityMainBinding
import com.example.feature.auth.ui.AuthFragment
import com.example.feature.main.ui.MainContainerFragment
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: AppRootViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.isLoggedIn.collect { isLoggedIn ->
                    val currentTag = supportFragmentManager.findFragmentById(binding.fragmentContainer.id)?.tag
                    val targetTag = if (isLoggedIn) MAIN_TAG else AUTH_TAG
                    if (currentTag == targetTag) return@collect

                    supportFragmentManager.commit {
                        replace(
                            binding.fragmentContainer.id,
                            if (isLoggedIn) MainContainerFragment() else AuthFragment(),
                            targetTag,
                        )
                    }
                }
            }
        }
    }

    private companion object {
        const val AUTH_TAG = "auth"
        const val MAIN_TAG = "main"
    }
}
