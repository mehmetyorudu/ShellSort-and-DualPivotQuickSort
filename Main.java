import java.util.Random;
import java.util.Scanner;
import java.util.Timer;

public class Main {
    public static void main(String[] args) {
        int n=0 ;
        Scanner scanner = new Scanner(System.in);

        do{
            System.out.println("Choose array size 1:1000 2:10.000 3:100.000");
            int arrSize = scanner.nextInt();
            if(arrSize ==1){
                n =1000;
                break;
            }
            else if(arrSize==2){
                n=10000;
                break;
            }
            else if (arrSize==3) {
                n=100000;
                break;
            }
            else System.out.println("Invalid array size. Choose [1-3]");
        }while (n==0);

        //Choosing array type
        int[] arr = new int[n];
        Random random = new Random();
        int arrT =0;
        do {
            System.out.println("Choose array type: 1:equal 2:random 3:increasing 4:decreasing");
            arrT = scanner.nextInt();
            if(arrT ==1){
                //equal array
                int a =random.nextInt(n);
                for (int i = 0; i < n; i++) {
                    arr[i] = a;
                }
            }
            else if(arrT ==2){
                //Random filled array
                for (int i = 0; i < n; i++) {
                    arr[i] = random.nextInt(n);
                }
            }
            else if(arrT ==3){
                //increasing array
                for (int i = 0; i < n ; i++){
                    arr[i] = i;
                }
            }
            else if (arrT==4) {
                //decreasing array
                for (int i = 0; i < n; i++) {
                    arr[i] = n - i - 1;
                }
            }
            else System.out.println("Invalid array type. Choose between [1-4]");
        }while (arrT<1||arrT>4 );

        int sortingType =0;
        //Choosing sorting type
        while (true){
            System.out.println("Choose sorting type 1:dualPivotQuickSort 2:shellSort");
            sortingType = scanner.nextInt();
            if(sortingType==1){
                long Start = System.nanoTime();
                Sorting.dualPivotQuicksort(arr, 0, arr.length - 1, 3);
                long Time = System.nanoTime() - Start;
                System.out.println("dualPivotQuicksort Time: " + Time + "ns");

                break;
            }
            else if (sortingType ==2) {
                long Start = System.nanoTime();
                Sorting.shellSort(arr);
                long Time = System.nanoTime() - Start;
                System.out.println("shellSort Time: " + Time + "ns");

                break;
            }
            else System.out.println("Invalid value.Choose between [1,2]");
        }

        //printing the array
        int printChoice =0;
        while (true){
            System.out.println("Do you want to print the array 1:Yes 2:No");
            printChoice = scanner.nextInt();
            if (printChoice ==1){
                Sorting.printArray(arr);
                break;
            }
            else if(printChoice ==2)
                break;
            else System.out.println("Invalid value.");
        }
    }
}