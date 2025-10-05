package cartes;

public enum Type {
	FEU("feu"), ESSENCE("essence"), CREVAISON("crevaison"), ACCIDENT("accident");
	
	private String description;
	
	private Type(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}
}
