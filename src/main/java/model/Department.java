package model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class Department {

	private int id;
	private String name;
	private String description;
		
	public Department(){
		
	}
	
	
	public Department(int id,String name,String description) {
		
		this.id=id;
		this.name=name;
		this.description=description;
		
	}
	
}
