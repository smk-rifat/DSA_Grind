class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int idx = 0;
        Node[] array = new Node[map.size()];

        for(Integer key : map.keySet()){
            Node node = new Node(key, map.get(key));
            array[idx++] = node;
        }
        Arrays.sort(array, (a, b) ->b.frq - a.frq);

        int[] ans = new int[k];

        for(int i = 0; i < k; i++){
            ans[i] = array[i].key;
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
