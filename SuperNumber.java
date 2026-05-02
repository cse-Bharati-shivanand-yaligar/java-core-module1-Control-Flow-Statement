class SuperNumber{
	public static void main(String[] args) {
		int n = 1245;
		if(n>0)
        {
           int rem=0,es=0, os=0;
           for(int t=n;t>0;t=t/10)
           {
               rem=t%10;
               if(rem%2==0){
                     es+=rem;
               }
               else{
                     os+=rem;
               }
           }
           System.out.println("Number is: "+n);
           System.out.println("Event Digit sum is: "+es); 
           System.out.println("Odd Digit sum is: "+os);        
           if(es==os){
              System.out.println(n+" is Super Number ");
           }
           else{
              System.out.println(n+" is not Super Number ");
           }
        } 
        else{
            System.out.println("Negative Number");
        }        
	}
}