class Test 
{
    public static void main(String arg[])
     {
        String s = "Ram is a good boy and he is a good batsman";
        String[] w = s.split(" ");
        String res = "";

        for (int i = 0; i < w.length; i++)
         {
            if (w[i].equals("is"))
             {
                res = res + "was";
            }
             else 
             {
                res = res + w[i];
            }

            if (i < w.length - 1) 
            {
                res = res + " "; 
            }
        }

        System.out.println("mordified sentence: " + res);
    }
}
