public class OOPSBanner {

    // Main method to run the banner display
    public static void main(String[] args) {
        
        // Step 1: Call the methods ONLY ONCE and store the arrays
        String[] oPattern = getO();
        String[] pPattern = getP();
        String[] sPattern = getS();

        // Step 2: Use a standard for-loop to stitch them together row by row
        for (int i = 0; i < oPattern.length; i++) {
            System.out.println(oPattern[i] + "  " + oPattern[i] + "  " + pPattern[i] + "  " + sPattern[i]);
        }
    }

    public static String[] getO() {
        return new String[]{
            "  *****  ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "  *****  "
        };
    }

    public static String[] getP() {
        return new String[]{
            "******   ",
            "**    ** ",
            "**    ** ",
            "******   ",
            "**       ",
            "**       ",
            "**       "
        };
    }

    public static String[] getS() {
        return new String[]{
            " ******  ",
            "**    ** ",
            "**       ",
            " ******  ",
            "       **",
            "**    ** ",
            " ******  "
        };
    }
}

