class PrefixSum{
    static int[] prefixSum(int arr[]) 
    {
        int p[]=new int[arr.length];
        p[0]=arr[0];
        for (int i = 1; i < arr.length; i++) {
            p[i]=p[i - 1]+arr[i];
        }
        return p;
    }
    static int rangeQuery(int p[],int l,int r) {
        if (l==0)
            return p[r];
        return p[r]-p[l - 1];
    }
    public static void main(String[] args)
    {
        int arr[]={1, 2, 3, 4, 5};
        int prefix[]=prefixSum(arr);
        System.out.println(rangeQuery(prefix, 0, 1));
        System.out.println(rangeQuery(prefix, 1, 3));
        System.out.println(rangeQuery(prefix, 0, 4));

        // Multiple range queries
        System.out.println(rangeQuery(prefix, 1, 1));
        System.out.println(rangeQuery(prefix, 1, 3));
        System.out.println(rangeQuery(prefix, 1, 4));
    }
}