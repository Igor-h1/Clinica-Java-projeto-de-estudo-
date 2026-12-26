package tela;

import javax.swing.JOptionPane;
import administracao.Agenda;
import pessoa.Medico;

public class TelaPrincipal {

    public static void main(String[] args) {

        Agenda agenda = new Agenda();

        Medico[] medicos = {
            new Medico("Dra. Ana", "Cardiologia"),
            new Medico("Dr. Bruno", "Pediatria")
        };

        String[] botoes = {"Marcar consulta", "Ver agenda", "Sair"};
        int opcao;

        do {
            opcao = JOptionPane.showOptionDialog(null, "O que deseja fazer?", "Clínica",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                    null, botoes, botoes[0]);

            if (opcao == 0) {
                TelaAgendamento.abrir(agenda, medicos);
            } else if (opcao == 1) {
                JOptionPane.showMessageDialog(null, agenda.listar());
            }
        } while (opcao == 0 || opcao == 1);
    }
}
