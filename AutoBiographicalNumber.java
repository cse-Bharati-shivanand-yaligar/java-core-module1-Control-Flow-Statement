class AutoBiographicalNumber{
	public static void main(String[] args) {
		int n = 2020;
		if(n>0)
        {
          int rem=0, c=0, s=0;
          for(int t=n;t>0;t=t/10)
          {
              rem=t%10;
              c++;
              s+=rem;
          }
          System.out.println("Number is: "+n);
          System.out.println("Digit count is: "+c);
          System.out.println("Digit sum is: "+s);
          if(c==s){
              System.out.println(n+" is Autobiographical Number ");
          }
          else{
              System.out.println(n+" is not Autobiographical Number ");
          }
        }
        else{
            System.out.println("Negative Number");
        }
	}
}