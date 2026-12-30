package dev;

public class imprimante extends equipement {
	public equipement (int reference,int designation, String etat, String technologie) {
		super (reference, designation, etat);
		this.technologie = technologie;
	}
	public String technologie () { return technologie;}
	
	@override
	public String toString () {
		 return super.toString () +"tecjhnologie"+ technologie;
	}
	

	

}
