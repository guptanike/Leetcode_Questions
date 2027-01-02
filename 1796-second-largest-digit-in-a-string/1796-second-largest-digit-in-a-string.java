class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for (char i : s.toCharArray()) {
            if (Character.isDigit(i)) {
                set.add(i - '0');
            }
        }
        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list);
        if (list.size() < 2) {
            return -1;
        }
        return list.get(list.size() - 2);
    }
}