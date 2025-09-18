package reverse_array;
import java.util.Scanner;
public class reverse_array {
    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        System.out.print("Enter the size of array: ");
        int size=scanner.nextInt();
        int[] a=new int[size];
        System.out.print("Enter the elements of array: ");
        for(int i=0;i<size;i++){
            a[i]=scanner.nextInt();
        }
        System.out.print("Elements in array: ");
        for(int i=0;i<size;i++){
            System.out.print(a[i]+" ");
        }
        System.out.print("\nElements in reverse array: ");
        for(int i=0;i<size/2;i++){
            int temp=a[i];
            a[i]=a[size-i-1];
            a[size-i-1]=temp;
        }
        for(int i=0;i<size;i++){
            System.out.print(a[i]+" ");
        }
    }
}