class NeonNumber{
	public static void main(String[] args) {
		int n = 9;
		if(n>0)
        {        
            System.out.println("Number is: "+n);
            int sq=n*n;
            System.out.println("Number Square is: "+sq);
            int rem=0,s=0;
            for(int t=sq;t>0;t=t/10)
            {
              rem=t%10;
              s+=rem;
            }
           System.out.println("Digit sum of Square number is: "+s);
           if(s==n){
              System.out.println(n+" is Neon Number ");
           }
           else{
              System.out.println(n+" is not Neon Number ");
           }
        } 
        else{
            System.out.println("Negative Number");
        }        
	}
}