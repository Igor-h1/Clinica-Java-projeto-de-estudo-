package pessoa;

public class Medico extends Funcionario {
	private String especialidade;

	public Medico(String nome, String especialidade) {
        super(nome, "Médico");
        this.especialidade = especialidade;
    }

	public String getEspecialidade() {
		return especialidade;
	}
}
