package javaprj.studentmanagement;

public class Demoinheritance extends Payment {

	@Override
	int googlepay(int amount) {
		// TODO Auto-generated method stub
		return super.googlepay(amount);
	}

	public static void main(String[] args) {
		Demoinheritance p=new Demoinheritance();
		System.out.println(p.googlepay(500));
	}

}
