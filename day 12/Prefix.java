class Prefix{
    static int rangeQuery(int arr[],int l,int r)
    {
        int s=0;
        for(int i=l;i<=r;i++)
        {
            s+=arr[i];
        }
        return s;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println(rangeQuery(arr, 0,1 ));
        System.out.println(rangeQuery(arr,1,3));
        System.out.println(rangeQuery(arr,0,4));

        //find the sum of range queries
        //what if user ask sum of
        //(1,1),(1,3),(1,4)
        
    }
}