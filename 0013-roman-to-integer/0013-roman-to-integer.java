class Solution {
    public int romanToInt(String s) {
        int[] vals = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            vals[i] = value(s.charAt(i));
        }
        int res = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i + 1 < s.length() && vals[i] < vals[i + 1]) {
                res -= vals[i];
            } else {
                res += vals[i];
            }
        }
        return res;
    }

    private int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }
}   