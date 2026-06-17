class Test
{
	public static void main(String arg[])
	{
		int arr[]={5,8,6,7,3};
		System.out.println("original array: ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i] + " ");
		}
		int temp=0;
		int j;
		for(int i=0;i<arr.length;i++)
		{
           for(j=i+1;j<arr.length;j++)
           {
              if(arr[j]<arr[i])
              {
              	  temp=arr[i];
                  arr[i]=arr[j];
                  arr[j]=temp;
              }
           }
		}
		System.out.println();
		System.out.println("sorted array: ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.println("the smallest element: "+  arr[0]);
		System.out.println("the second smallest element: "+arr[1]);
		System.out.println("the biggest element: "+  arr[arr.length-1]);
		System.out.println("the second biggest element: "+  arr[arr.length-2]);

	}
}






