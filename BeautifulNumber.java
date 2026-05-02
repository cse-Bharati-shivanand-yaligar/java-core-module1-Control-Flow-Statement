class BeautifulNumber{
	public static void main(String[] args) {
		int n = 1234;
		if(n>0)
        { 
           int rem=0,ec=0, oc=0;
           for(int t=n;t>0;t=t/10)
           {
               rem=t%10;
               if(rem%2==0){
                     ec++;
               }
               else{
                     oc++;
               }
           }
           System.out.println("Number is: "+n);
           System.out.println("Even Digit count is: "+ec); 
           System.out.println("Odd Digit count is: "+oc);        
           if(ec==oc){
              System.out.println(n+" is Beautiful Number ");
           }
           else{
              System.out.println(n+" is not Beautiful Number ");
           }
        } 
        else{
            System.out.println("Negative Number");
        }        
	}
}