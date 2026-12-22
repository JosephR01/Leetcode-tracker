// Last updated: 12/22/2026, 2:29:40 PM
class Solution {
    public int[] gridIllumination(int n, int[][] lamps, int[][] queries) {

        Set<Long> lights = new HashSet<>();

        Map<Integer,Integer> cols = new HashMap<>();

        Map<Integer,Integer> rows = new HashMap<>();

        Map<Integer,Integer> kDiagonals = new HashMap<>();

        Map<Integer,Integer> skewDiagonals = new HashMap<>();

        for(int[] lamp: lamps){
            int r = lamp[0], c = lamp[1];
            long light = (long)(n*r+c);
            if(lights.contains(light))continue;
            
            lights.add(light);
            cols.put(c,cols.getOrDefault(c,0)+1);
            rows.put(r,rows.getOrDefault(r,0)+1);
            kDiagonals.put(r-c,kDiagonals.getOrDefault(r-c,0)+1);
            skewDiagonals.put(r+c, skewDiagonals.getOrDefault(r+c,0)+1);
        }
       
        int[] result = new int[queries.length];
        int index = 0;
        int[][] vectors = {{0,0},{0,1},{0,-1},{1,0},{-1,0},{-1,-1},{1,1},{1,-1},{-1,1}};
 
        for(int i=0; i<queries.length; i++){
            
            int r = queries[i][0], c = queries[i][1];
            boolean turnedOn = cols.getOrDefault(c,0)>0 || rows.getOrDefault(r,0)>0 || 
                                kDiagonals.getOrDefault(r-c,0)>0 || skewDiagonals.getOrDefault(r+c,0)>0;
            result[i] = turnedOn?1:0;

            for(int[] v: vectors ){
                int rr = r+v[0], cc = c+v[1];
                long light = (long)n*rr+cc;
               
                if(rr<0 || rr >= n || cc < 0 || cc >= n)continue;
                if(!lights.contains(light))continue;
               
                lights.remove(light); 
                reduce(cols,cc);
                reduce(rows,rr);
                reduce(kDiagonals,rr-cc);
                reduce(skewDiagonals,rr+cc);
            }

        }
        
        return result;
    }
    private void reduce(Map<Integer,Integer> map, int key){
        map.put(key, map.getOrDefault(key,0)-1);
        if(map.get(key) < 1)map.remove(key);
    }
    
}