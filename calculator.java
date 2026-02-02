public class calculator{

	public static int add(int num_1, int num_2){
		
		return num_1 + num_2 ;
	
	}
	
	public static int multiply(int num_A, int num_B){
		
		return num_A * num_B ;
	
	}
	
	public static int square(int number){
		
		return number * number ;
	
	}
	
	public static void main(String[] args){
	
		int calc_1, calc_2;
	
		calc_1 =  square( add( multiply(3,4), multiply(5,7)) );
		
		calc_2 =  add( square(add(4,7)) , square(add(8,3)) );
		
		System.out.println("(3*4 + 5*7)^2 = " + calc_1);
		
		System.out.println("(4+7)^2 + (8+3)^2 = " + calc_2);
	
	}


}