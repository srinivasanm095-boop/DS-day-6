public class SubArrayMax {
    public static void main(String[] args) {
        int a[]={1,2,3};
        int max=a[0],sum=0;
        for(int n:a){
            sum=Math.max(n,sum+n);
            max=Math.max(max,sum);
        }
        System.out.println(max);

    }
    
}
