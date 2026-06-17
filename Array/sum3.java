class Test
{
 public static void main(String[] args)
  {
	int arr[]={10,20,30,40,50};
	int i;
	for(i=0;i<arr.length;i++)
	{
		System.out.println(arr[i]);
	}
	
	System.out.println("the sum of 1st and last elements is : "+(arr[0]+arr[arr.length-1]));

  }
}