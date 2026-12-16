class Solution {
    public int[] topKFrequent(int[] nums, int k) {
            Map<Integer, Integer> frequency = new HashMap<>();
            List<Integer>[] track = new List[nums.length + 1];
            for (int i = 0; i <= nums.length; i++) {
                track[i] = new ArrayList<>();
            }
            for (int n : nums) {
                frequency.put(n, frequency.getOrDefault(n, 0) + 1);
            }
            for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
                track[entry.getValue()].add(entry.getKey());
            }
            int[] res = new int[k];
            int idx = 0;
            for (int i = track.length - 1; i >= 0 && idx < k; i--) {
                if (!track[i].isEmpty()) {
                    for(int m = 0; m< track[i].size(); m++ ){
                        res[idx++] = track[i].get(m);
                        if(idx == k){
                            return res;
                        }
                    }
                   
                }
            }

        return res;
        }
    }
