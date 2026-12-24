package entities;

import java.time.LocalDate;

public final class IndividualClient extends Client {

	private String cpf;
	private LocalDate birthDate;
	
	public IndividualClient() {}
	
	public IndividualClient(int id, String name, String email, String cpf, LocalDate birthDate) {
		super(id, name, email);
		this.cpf = cpf;
		this.birthDate = birthDate;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	@Override
	public double discount() {
		return 0.05;
	}
	
}
