package pepjebs.pigs_have_litters;

public final class LitterSizes {
    private LitterSizes() {}

    public static int pick(String settings, int roll) {
        if (roll < 0 || roll >= 100) throw new IllegalArgumentException("roll outside 0..99");
        int total = 0, selected = 0;
        if (settings != null) {
            try {
                for (String entry : settings.split(",", -1)) {
                    String[] pair = entry.split(":", -1);
                    if (pair.length != 2) return fallback(roll);
                    int weight = Integer.parseInt(pair[0].trim());
                    int size = Integer.parseInt(pair[1].trim());
                    if (weight < 0 || weight > 100 || size < 1 || size > 64) return fallback(roll);
                    total += weight;
                    if (total > 100) return fallback(roll);
                    if (selected == 0 && roll < total) selected = size;
                }
            } catch (NumberFormatException ignored) {
                return fallback(roll);
            }
        }
        return total == 100 ? selected : fallback(roll);
    }

    private static int fallback(int roll) {
        return pick(PigsHaveLittersMod.DEFAULT_LITTER_CHANCES, roll);
    }
}
