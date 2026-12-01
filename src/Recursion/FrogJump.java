package Recursion;

public class FrogJump {
    static int waysOFJump(int[] h,int n,int idx){
        if(idx==n-1) return 0;
        int way1 = waysOFJump(h,n,idx+1) + Math.abs(h[idx+1] -h[idx]);

        if(idx==n-2) return way1;
        int way2 = waysOFJump(h,n,idx+2)  + Math.abs(h[idx+2] - h[idx]);
        return Math.min(way1,way2);
    }
    public static void main(String[] args) {
        int[] h = {10,30,40,20};
        System.out.println("Minimum distance between both Ways is:"  + waysOFJump(h,h.length,0));

    }
}
