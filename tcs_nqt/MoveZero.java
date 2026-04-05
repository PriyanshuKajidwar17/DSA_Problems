public class MoveZero {
    public static void main(String[] args) {
    int arr[]={1,0,2,0,3,0,4,5};

    // 2nd aproach
    int j=0;
    for(int i=0;i<arr.length;i++)
    {
        if(arr[i]!=0)
        {
            //swap
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;

            j++;
        }
    }

    //print the array 
    for(int num: arr)
    {
        System.out.print(num+" ");
    }




    /*
    1st Approach 
    int index =0;
    for(int i=0;i<arr.length;i++)
    {
        if(arr[i]!=0)
        {
           arr[index]=arr[i];
           index++;
        }
    }

    for(int i=index;i<arr.length;i++)
    {
        arr[i]=0;
    }
    System.out.println("======================");
    // print result
        System.out.print("Array after moving zeros: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
            */
    }
    
}
