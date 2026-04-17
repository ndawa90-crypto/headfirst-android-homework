package com.hfad.guessinggame

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import com.hfad.guessinggame.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: GameViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        viewModel = ViewModelProvider(this)[GameViewModel::class.java]
        updateScreen()

        binding.guessButton.setOnClickListener {
            viewModel.makeGuess(binding.guessInput.text.toString())
            binding.guessInput.text?.clear()
            updateScreen()

            if (viewModel.isWon() || viewModel.isLost()) {
                val action = GameFragmentDirections
                    .actionGameFragmentToResultFragment(viewModel.getResult())
                view.findNavController().navigate(action)
            }
        }
    }

    private fun updateScreen() {
        binding.wordText.text = viewModel.secretWordDisplay.toCharArray().joinToString(" ")
        binding.incorrectText.text = "Wrong: ${viewModel.incorrectGuesses}"
        binding.livesText.text = "Lives left: ${viewModel.livesLeft}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
