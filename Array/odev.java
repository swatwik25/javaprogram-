//


class Test
{
 public static void main(String[] args)
  {
	int arr[]={11,20,31,40,51};
	int i;
	for(i=0;i<arr.length;i++)
	{
		System.out.println("the "+i+" element of the array is: "+arr[i]);
	}
	i=arr[2];
	if (i%2==0)
	{
		System.out.println("3rd element is even");
	}
	else 
	{
		System.out.println("3rd element is odd");
	}

  }
}


