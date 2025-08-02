public class Sorting {
    static void printArray(int arr[])
    {
        int n = arr.length;
        for (int i=0; i<n; ++i)
            System.out.print(arr[i] + " ");
        System.out.println();
    }
        static int shellSort(int[] arrayToSort){
            int length = arrayToSort.length;
            //Starting with big gap then reducing it
            for(int gap =length/2; gap>0; gap/=2){
                for (int i=gap; i<length; i++){
                    int temp = arrayToSort[i];

                    int j;
                    for (j=i; j>=gap&&arrayToSort[j-gap] >temp; j-=gap){
                        arrayToSort[j]= arrayToSort[j-gap];
                    }
                    arrayToSort[j]=temp;
                }
            }
            return 0;
        }
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public static void dualPivotQuicksort(int[] a, int left,int right, int div) {
        int len = right - left;
        //inserting the little array
        if (len < 27) {
            for (int i = left + 1; i <= right; i++) {

                for (int j = i; j > left && a[j] < a[j - 1]; j--) {
                    swap(a, j, j - 1);
                }
            }
            return;
        }
        int third = len / div;
        // "medians"
        int m1 = left + third;
        int m2 = right - third;
        if (m1 <= left) {
            m1 = left + 1;
        }
        if (m2 >= right) {
            m2 = right - 1;
        }
        if (a[m1] < a[m2]) {
            swap(a, m1, left);
            swap(a, m2, right);
        }
        else {
            swap(a, m1, right);
            swap(a, m2, left);
        }
        // pivots
        int pivot1 = a[left];
        int pivot2 = a[right];
        // pointers
        int little = left + 1;
        int bigger = right - 1;
        // sorting part
        for (int k = little; k <= bigger; k++) {
            if (a[k] < pivot1) {
                swap(a, k, little++);
            }
            else if (a[k] > pivot2) {
                while (k < bigger && a[bigger] > pivot2) {
                    bigger--;
                }
                swap(a, k, bigger--);
                if (a[k] < pivot1) {
                    swap(a, k, little++);
                }
            }
        }
        // swaps
        int dist = bigger - little;
        if (dist < 13) {
            div++;
        }
        swap(a, little - 1, left);
        swap(a, bigger + 1, right);
        // subarrays
        dualPivotQuicksort(a, left, little - 2, div);
        dualPivotQuicksort(a, bigger + 2, right, div);

        // equal elements
        if (dist > len - 13 && pivot1 != pivot2) {
            for (int k = little; k <= bigger; k++) {
                if (a[k] == pivot1) {
                    swap(a, k, little++);
                }
                else if (a[k] == pivot2) {
                    swap(a, k, bigger--);
                    if (a[k] == pivot1) {
                        swap(a, k, little++);
                    }
                }
            }
        }
        // subarray
        if (pivot1 < pivot2) {
            dualPivotQuicksort(a, little, bigger, div);
        }
    }
}
