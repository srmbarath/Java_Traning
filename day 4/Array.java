class Array {

    static void insertAtStart(int arr[], int val)
    {
        int arr1[] = new int[arr.length + 1];

        for(int i = arr1.length - 1; i > 0; i--)
        {
            arr1[i] = arr[i - 1];
        }

        arr1[0] = val;

        display(arr1);
    }

    static void insertAtPosition(int arr[], int val, int pos)
    {
        int arr1[] = new int[arr.length + 1];

        for(int i = 0; i < pos; i++)
        {
            arr1[i] = arr[i];
        }

        arr1[pos] = val;

        for(int i = pos + 1; i < arr1.length; i++)
        {
            arr1[i] = arr[i - 1];
        }

        display(arr1);
    }

    static void insertAtEnd(int arr[], int val)
    {
        int arr1[] = new int[arr.length + 1];

        for(int i = 0; i < arr.length; i++)
        {
            arr1[i] = arr[i];
        }

        arr1[arr.length] = val;

        display(arr1);
    }

    static void display(int arr[])
    {
        System.out.println();

        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i] + "");
        }

        System.out.println();
    }

    public static void main(String[] args)
    {
        //array is a collection of element
        //data(same type data type)
        //which data in contiguous manner
        //and its index start from 0
        //and last index n-1

        //syntax
        //datatype arrayName[]={e1,e2,...};
        //datatype[] arrayName={e1,e2,....};

        //int arr[] == declaration
        //int arr1[]={1,2,3,4,5};
        //int arr2[]=new int[10]; //0

        //float arr2[]=new float[10];
        //char arr2[]=new char[10];

        //insertion
        //at start

        int arr1[] = {1, 2, 3, 4, 5};
        int val = 11;

        insertAtStart(arr1, val);

        insertAtPosition(arr1, 20, 2);

        insertAtEnd(arr1, 30);
    }
}