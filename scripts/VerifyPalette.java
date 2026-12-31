import org.lins.mmmjjkx.rykenslimefuncustomizer.libraries.colors.CMIChatColor;

/** Checks the packaged addon's custom palette and shared vanilla lookup cache. */
class VerifyPalette {
    public static void main(String[] args) {
        CMIChatColor sample = CMIChatColor.getClosest("#3401DF");
        if (sample == null || !"0000c8".equals(sample.getHex())
                || sample != CMIChatColor.getClosest("3401DF")) {
            throw new AssertionError("Repeated color lookup failed");
        }
        if (CMIChatColor.getClosestVanilla("0178AB") == null) {
            throw new AssertionError("No vanilla color match");
        }
        // The lowercase spelling forces a cache miss for the same RGB value.
        CMIChatColor actual = CMIChatColor.getClosest("3401df");
        if (actual != sample) {
            throw new AssertionError("A vanilla alias changed the custom palette");
        }
    }
}
