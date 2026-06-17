//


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
	int s=0;
	for(i=1;i<=4;i=i+2)
	{
       s=s+arr[i];
	}
	System.out.println("the sum of 1st and 3rd index elements is : "+s);

  }
}


