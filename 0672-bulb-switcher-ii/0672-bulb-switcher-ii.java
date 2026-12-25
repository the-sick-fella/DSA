class Solution {
    public int flipLights(int n, int presses) {
        n = Math.min(n, 6);
        presses = Math.min(presses, 3);
        Set<String> set = new HashSet<>();
        boolean[] bulbs = new boolean[n];
        for (int button = 1; button <= 4; button++) {
            getStatus(bulbs, set, n, presses, button);
        }
        return set.size();
    }

    void getStatus(boolean[] bulbs, Set<String> set, int n, int presses, int button) {
        if (presses == 0) {
            StringBuilder sb = new StringBuilder();
            for (boolean bulb : bulbs) {
                if (bulb)
                    sb.append('t');
                else
                    sb.append('f');
            }
            set.add(sb.toString());
            return;
        }

        boolean[] copy = bulbs.clone();
        switch (button) {
            case 1:
                for (int i = 0; i < n; i++) {
                    copy[i] = !copy[i];
                }
                break;

            case 2:
                for (int i = 0; i < n; i++) {
                    if (i % 2 == 1)
                        copy[i] = !copy[i];
                }
                break;

            case 3:
                for (int i = 0; i < n; i++) {
                    if (i % 2 == 0)
                        copy[i] = !copy[i];
                }
                break;

            default:
                for (int i = 0; i < n; i++) {
                    if (i % 3 == 0)
                        copy[i] = !copy[i];
                }
                break;
        }

        for (int b = 1; b <= 4; b++) {
            getStatus(copy, set, n, presses - 1, b);
        }
    }
}