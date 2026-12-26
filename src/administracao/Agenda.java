package administracao;

import java.util.ArrayList;
import pessoa.Medico;
import pessoa.Paciente;

public class Agenda {

    private ArrayList<String> consultas = new ArrayList<>();
    private ArrayList<String> ocupados = new ArrayList<>();

    public boolean marcar(Paciente paciente, Medico medico, String horario) {
        String chave = medico.getNome() + " " + horario;

        if (ocupados.contains(chave)) {
            return false;
        }

        ocupados.add(chave);
        consultas.add(horario + " - " + paciente.getNome() + " (" + paciente.getTelefone()
                + ") com " + medico.getNome() + ", " + medico.getEspecialidade());
        return true;
    }

    public String listar() {
        if (consultas.isEmpty()) {
            return "Nenhuma consulta marcada.";
        }

        String texto = "";
        for (String consulta : consultas) {
            texto += consulta + "\n";
        }
        return texto;
    }
}
