package cl.unab.transferenciadatosfragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.navArgs
import cl.unab.transferenciadatosfragment.databinding.FragmentRespuestBinding


class RespuestFragment : Fragment() {

    private var _binding: FragmentRespuestBinding? = null
    private val binding get() = _binding!!

    private val args: RespuestFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentRespuestBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.txtRespuest.text = "Nombre: ${args.nombre}\nApellido: ${args.apellido}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}