package com.hfad.bitsandpizzas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.ChipGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class OrderFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_order, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val toolbar = view.findViewById<MaterialToolbar>(R.id.toolbar)
        (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)

        val pizzaChoices = view.findViewById<RadioGroup>(R.id.pizza_choices)
        val toppings = view.findViewById<ChipGroup>(R.id.toppings_group)
        val glutenFree = view.findViewById<CheckBox>(R.id.gluten_free)
        val fab = view.findViewById<FloatingActionButton>(R.id.fab_order)

        fab.setOnClickListener {
            val pizza = when (pizzaChoices.checkedRadioButtonId) {
                R.id.radio_margherita -> "Маргарита"
                R.id.radio_pepperoni -> "Пепперони"
                else -> "Вегетарианская"
            }

            val chips = mutableListOf<String>()
            for (i in 0 until toppings.childCount) {
                val chip = toppings.getChildAt(i) as com.google.android.material.chip.Chip
                if (chip.isChecked) chips += chip.text.toString()
            }

            val orderText = buildString {
                append("Заказ: $pizza")
                if (chips.isNotEmpty()) append("\nТоппинги: ${chips.joinToString()}")
                if (glutenFree.isChecked) append("\nОснова: без глютена")
            }

            Snackbar.make(view, orderText, Snackbar.LENGTH_LONG).show()
        }
    }
}
