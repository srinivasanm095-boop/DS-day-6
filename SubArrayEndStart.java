public class SubArrayEndStart {
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.println("start:"+i);
                System.out.println("end:"+j);
                System.out.println("subarray:");
                for(int k=j;k<=j;k++){
                    System.out.println(arr[k]+" ");
                }
                System.out.println();
            }
        }
    }
    
}
