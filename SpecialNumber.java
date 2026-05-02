class SpecialNumber{
	public static void main(String[] args) {
		int n = 59;
		if(n>0)
        {
           int rem=0, p=1, s=0,sum=0;
           for(int t=n;t>0;t=t/10)
           {
              rem=t%10;
              p*=rem;
              s+=rem;
           }
           System.out.println("Number is: "+n);
           System.out.println("Digit product is: "+p);
           System.out.println("Digit sum is: "+s);
           sum=p+s;
           System.out.println("Sum of digit sum and product is: "+sum);
           if(sum==n){
              System.out.println(n+" is Special Number ");
           }
           else{
              System.out.println(n+" is not Special Number ");
           }
        } 
        else{
            System.out.println("Negative Number");
        }        
	}
}