package dev;

public class appareilphoto extends equipement {
	public equipement (int reference,int designation, String etat, int megapixel) {
		super (reference, designation, etat);
		this.megapixel = megapixel;
	}
	public int getMegapixel () { return megapixel;}
	
	@override
	public String toString () {
		 return super.toString () +"megapixel"+ megapixel;
	}
	

}
