package tela;

import javax.swing.JOptionPane;
import administracao.Agenda;
import pessoa.Medico;
import pessoa.Paciente;

public class TelaAgendamento {

    public static void abrir(Agenda agenda, Medico[] medicos) {

        String nome = JOptionPane.showInputDialog("Nome do paciente:");
        if (nome == null || nome.isBlank()) {
            return;
        }

        String telefone = JOptionPane.showInputDialog("Telefone:");
        if (telefone == null || telefone.isBlank()) {
            return;
        }

        String[] opcoes = new String[medicos.length];
        for (int i = 0; i < medicos.length; i++) {
            opcoes[i] = medicos[i].getNome() + " - " + medicos[i].getEspecialidade();
        }

        Object escolha = JOptionPane.showInputDialog(null, "Escolha o médico:", "Médico",
                JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);
        if (escolha == null) {
            return;
        }

        Medico medico = medicos[0];
        for (int i = 0; i < opcoes.length; i++) {
            if (opcoes[i].equals(escolha)) {
                medico = medicos[i];
            }
        }

        String[] horarios = {"08:00", "09:00", "10:00", "14:00", "15:00"};
        Object horario = JOptionPane.showInputDialog(null, "Escolha o horário:", "Horário",
                JOptionPane.QUESTION_MESSAGE, null, horarios, horarios[0]);
        if (horario == null) {
            return;
        }

        Paciente paciente = new Paciente(nome, telefone);

        if (agenda.marcar(paciente, medico, horario.toString())) {
            JOptionPane.showMessageDialog(null, "Consulta marcada!");
        } else {
            JOptionPane.showMessageDialog(null, "Esse médico já está ocupado nesse horário.");
        }
    }
}
