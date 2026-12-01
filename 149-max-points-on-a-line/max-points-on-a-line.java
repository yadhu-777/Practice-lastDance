class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        int maxCount = 0;
        for(int i = 0;i<n;i++){
            Map<String,Integer> mpp = new HashMap<>();
            int samepoint = 1;
            int count = 0;

            for(int j = i+1;j<n;j++){
                int dx = points[i][0] - points[j][0];
                int dy = points[i][1]- points[j][1];


                if(dx == 0 && dy == 0){
                    samepoint++;
                    continue;
                }

                int g = gcd(dx,dy);

                if(g!=0){
                    dx /=g;
                    dy /=g;
                }

                String str = dx + "/" + dy;
                mpp.put(str,mpp.getOrDefault(str,0)+1);
                count=Math.max(mpp.get(str),count);
            }
            maxCount = Math.max(maxCount, count+samepoint);

        }
        return maxCount;
    }

    private int gcd(int a,int b){
        if(b!=0){
            return gcd(b,(a % b));
        }
        return a;
    }
}