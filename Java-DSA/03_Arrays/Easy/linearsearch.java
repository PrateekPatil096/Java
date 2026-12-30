import java.util.*;
public class linearsearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the size of array");
        int n=sc.nextInt();
        
        int [] arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         System.out.println("Enter the target");
        int target = sc.nextInt();

        for(int i=0;i<n;i++){
            if(arr[i]==target){
                System.out.println("index of elememt is: "+i);
            }
        }
       

    }

}
