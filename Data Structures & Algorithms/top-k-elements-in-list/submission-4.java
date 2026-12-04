class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int n = nums.length;
        @SuppressWarnings("unchecked")
        List<Integer>[] bucket = new List[n + 1];
        int[] ans = new int[k];

        for(int key : map.keySet()){
            int frq = map.get(key);
            if(bucket[frq] == null) bucket[frq] = new ArrayList<>();
            bucket[frq].add(key);
        }
        int idx = 0, i = n;

        while(idx < k && i >= 0){
            List<Integer> curB = bucket[i];
            if(curB != null && !curB.isEmpty()){
                for(Integer v : curB){
                    ans[idx++] = v;
                    if(idx >= k) break;
                }
            }
            i--;
        }
        

        return ans;

        
    }
}
class Node {
    int key, frq;
    Node(int key, int frq){
        this.key = key;
        this.frq = frq;
    }
}
