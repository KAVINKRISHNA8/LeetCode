public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        long i=1;
        long j=n;

        while (i<j) {
            long mid=i+(j-i)/2;
            if (isBadVersion((int)mid)) {
                j=mid;
            } 
            else {
            i=mid+1;
            }
        }

        return (int)i;
    }
}