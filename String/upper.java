// convet the upper case letter to lower case and lower to upper



class Test
 {
    public static void main(String arg[])
     {
        String s = "RAm Is A Go2d Boy";
        String result = "";

        for (int i = 0; i < s.length(); i++) 
        {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z')
             {
               
                result = result + (char)(ch + 32);
            }
             else 
             	if (ch >= 'a' && ch <= 'z') 
             	{   
                result = result + (char)(ch - 32);
            } 
            else 
            {
                result = result + ch;
            }
        }

        System.out.println(result);
    }
}
