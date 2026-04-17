package com.hfad.bitsandpizzasbinding

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.google.android.material.snackbar.Snackbar
import com.hfad.bitsandpizzasbinding.databinding.FragmentOrderBinding

class OrderFragment : Fragment() {

    private var _binding: FragmentOrderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)

        binding.fabOrder.setOnClickListener {
            val pizza = when (binding.pizzaChoices.checkedRadioButtonId) {
                R.id.radio_margherita -> "Маргарита"
                R.id.radio_pepperoni -> "Пепперони"
                else -> "Вегетарианская"
            }

            val extras = mutableListOf<String>()
            for (i in 0 until binding.toppingsGroup.childCount) {
                val chip = binding.toppingsGroup.getChildAt(i) as Chip
                if (chip.isChecked) extras += chip.text.toString()
            }

            val summary = buildString {
                append("Заказ: $pizza")
                if (extras.isNotEmpty()) append("\nТоппинги: ${extras.joinToString()}")
                if (binding.glutenFree.isChecked) append("\nОснова: без глютена")
            }
            Snackbar.make(binding.root, summary, Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
