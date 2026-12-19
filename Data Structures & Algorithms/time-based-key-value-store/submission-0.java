class TimeMap {
    private Map<String, List<Pair<Integer, String>>> mp;

    public TimeMap() {
        mp = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        mp.putIfAbsent(key, new ArrayList<>());
        mp.get(key).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {
        if (!mp.containsKey(key)) {
            return "";
        }

        List<Pair<Integer, String>> list = mp.get(key);
        int l = 0, r = list.size() - 1;
        String res = "";

        while (l <= r) {
            int m = l + (r - l) / 2;
            if (list.get(m).getKey() <= timestamp) {
                res = list.get(m).getValue();
                l = m + 1;
            } else {
                r = m - 1;
            }
        }
        return res;
    }
}