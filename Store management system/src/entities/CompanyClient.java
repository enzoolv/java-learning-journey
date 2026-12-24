package entities;

public final class CompanyClient extends Client {
	
	private String cnpj;
	private Integer employeesNumber;
	
	public CompanyClient() {}
	
	public CompanyClient(int id, String name, String email, String cnpj, Integer employeesNumber) {
		super(id, name, email);
		this.cnpj = cnpj;
		this.employeesNumber = employeesNumber;
	}

	public String getCnpj() {
		return cnpj;
	}

	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}

	public Integer getEmployeesNumber() {
		return employeesNumber;
	}

	public void setEmployeesNumber(Integer employeesNumber) {
		this.employeesNumber = employeesNumber;
	}

	@Override
	public double discount() {
		return 0.10;
	}
	
}
