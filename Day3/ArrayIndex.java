public class ArrayIndex{
    public static void main (String [] args){
    int arr[]={1,2,3,4};
        try{
            System.out.println(arr[10]);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("String is null");
        }
    }
}