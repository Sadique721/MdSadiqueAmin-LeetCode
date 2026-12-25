
import java.util.*;

class Solution {

    public int flipLights(int n, int presses) {

        n = Math.min(n, 3);

        // Initially all bulbs are ON
        String initial = "1".repeat(n);

        Set<String> current = new HashSet<>();
        current.add(initial);

        // Four button patterns
        String[] buttons = {
            "111",
            "010",
            "101",
            "100"
        };

        for (int p = 0; p < presses; p++) {

            Set<String> next = new HashSet<>();

            for (String state : current) {

                for (String button : buttons) {

                    char[] bulbs = state.toCharArray();

                    for (int i = 0; i < n; i++) {

                        if (button.charAt(i) == '1') {

                            bulbs[i] =
                                bulbs[i] == '1' ? '0' : '1';
                        }
                    }

                    next.add(new String(bulbs));
                }
            }

            current = next;
        }

        return current.size();
    }
}
