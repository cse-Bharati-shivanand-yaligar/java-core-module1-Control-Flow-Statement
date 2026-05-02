class IfStatement{
	public static void main(String[] args) {
		System.out.println("If Statement");
		System.out.println("----------------------");
		int n=-20;
		System.out.println("Value of n: "+n);
		if( (n > 0) && (n % 2 == 0)){
			System.out.println(n+" is positive & even");
		}
		if( (n > 0) && (n % 2 != 0)){
			System.out.println(n+" is positive & odd");
		}
		if( (n < 0) && (n % 2 == 0)){
			System.out.println(n+" is negative & even");
		}
		if( (n < 0) && (n % 2 != 0)){
			System.out.println(n+" is negative & odd");
		}
	}
}