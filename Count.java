public class Count {
    public static void main(String[] args) {
        int arr[]={1,2,3};
        int count=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                count++;
            }

        }
        System.out.println("total subarray:"+count);
    }
    
}
