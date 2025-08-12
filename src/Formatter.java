import java.util.*;

public class Formatter {

    public Formatter() {
    }

    List<Map.Entry<Long, String>> dividersList = Arrays.asList(new AbstractMap.SimpleEntry<>(60L, "seconds"),
            new AbstractMap.SimpleEntry<>(60L, "minutes"),
            new AbstractMap.SimpleEntry<>(24L, "hours"),
            new AbstractMap.SimpleEntry<>(365L, "days"),
            new AbstractMap.SimpleEntry<>(0L, "years"));

    String formatDuration(long duration) {

        if (duration < 0L) {
            throw new RuntimeException("Negative values are not acceptable.");
        }

        if (duration == 0L) {
            return "now";
        }

        List<String> result = new ArrayList<>();

        for (Map.Entry<Long, String> divider : dividersList) {
            if (duration != 0L) {
                long unitValue = duration;
                if (divider.getKey() != 0L) {
                    unitValue %= divider.getKey();
                    duration -= duration % divider.getKey();
                    duration /= divider.getKey();
                }
                if (unitValue != 0L) {
                    String str = unitValue + " " + divider.getValue();
                    if (unitValue == 1L) {
                        str = str.substring(0, str.length() - 1);
                    }
                    result.add(str);
                }
            }
        }

        if (result.size() == 1) {
            return result.get(0);
        }

        Collections.reverse(result);

        return String.join(" and ",
                String.join(", ", result.subList(0, result.size() - 1)),
                result.get(result.size() - 1));
    }
}
