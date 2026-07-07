 public class BinarySearch {
 public static void main(String[] args) {
    //nums = [-1, 0, 3, 5, 9, 12] search 9
    //find lower bound element which is grater than or equal to the target: 
    //find first occurance of elemnt4 
    //find upper bound
    int arr[]={ 0, 3, 5, 9, 12};
    int target=5;
    int low=0;
    int high=arr.length-1;
    int ans=-1;
    while(low<=high)
    {
        int mid=low+(high-low)/2;
        if(arr[mid]<target)
        {
            ans =mid;
           high=mid-1;
           //low=mid+1;
        }
        else low=mid+1;
        // else if (arr[mid]<target) {
        //     low=mid+1;
        // }
        // else
        //     high=mid-1;

    }

    System.out.println(ans);
 }
}
