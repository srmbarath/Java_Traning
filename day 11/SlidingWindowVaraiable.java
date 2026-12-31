
//Variable size window 
//longest,shortest
//largest,smallest


//two pointer
// left pointer : remove element {Shrink Window}
//right pointer : add element {expand window}

class SlidingWindowVariable
{
    static int slidingWindow(int arr[], int t)
    {
        int l=0;
        int s=0;
        int m=Integer.MAX_VALUE;

        for(int r=0; r<arr.length; r++)
        {
            s+=arr[r];  // Expand window
            while(s>=t)  //shrink window if sum is greater or equal
            {
                int c=r-l+1;//find the length of satisfied window
                m=Math.min(m,c);
                s-=arr[l]; // Remove left element
                l++; // Shrink window
            }
        }
        return m == Integer.MAX_VALUE ? 0 : m;
    }

    public static void main(String[] args)
    {
        int arr[] = {2, 3, 1, 2, 4, 3};
        int t = 7;
        System.out.println(slidingWindow(arr, t));
    }
}


