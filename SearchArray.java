import java.util.*;
public class SearchArray {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("ENTER THE SIZE OF THE ARRAY :");
    int size=sc.nextInt();

    int arr[];
    arr=new int[size];

    System.out.println("ENTER "+size+" ELEMENTS OF THE ARRAY :");
    for(int i=0;i<size;i++)
    {
       arr[i]=sc.nextInt(); 
    }
    System.out.println("Enter the elememt you want to check :");
    int search = sc.nextInt();
    
    boolean found = false;

    for(int i=0;i<size;i++){
    if(arr[i]==search)
    {
        System.out.println("Your array element "+search+" at location "+(i+1)+" ");
        found = true;
    }
    
   } 
   if(found==false){
      System.out.println("Your array element are not found");
   }
   
}
}
