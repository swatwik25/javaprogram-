class Test
{

	public static void main(String arg[])
	{
		String s = "Ram is a good boy and he is a good batsman";
		String words[]=s.split(" ");
        String search = "good";
            int c=0;
        	int i;
        	for(i=0;i<words.length;i++)
        	{  
        		  
        		    if (words[i].equals(search)) 
			       { 
			            c++;
			        } 
        	}
        	if (c==0) 
			        {
			            System.out.println("Word not found: " + search);
			        }
			        else
				        {
				        	System.out.println("Word found: " + search+ " "+c+" times");
				        }
	}
}








