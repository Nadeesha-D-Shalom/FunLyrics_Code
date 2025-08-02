public class LyricsPrinter {
    public static void main(String[] args) throws InterruptedException {
        String RESET = "\u001B[0m";
        String RED = "\u001B[31m";
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String BLUE = "\u001B[34m";
        String PURPLE = "\u001B[35m";
        String CYAN = "\u001B[36m";

        printWithDelay(RED + "සංසාරයේ මා හමුවී තියේදෝ" + RESET);
        printWithDelay(GREEN + "දෑසේ ඉනාවේ මා මත් වුනාදෝ" + RESET);
        printWithDelay(YELLOW + "මේ හුදකලාවේ සීතල සැඳෑවේ" + RESET);
        printWithDelay(BLUE + "ඔබ හමුවුනේ මා ගං තීරයේදී" + RESET);
        printWithDelay(PURPLE + "මේ මල් තුරුල්ලේ ඔබ මල් කිරිල්ලී" + RESET);
        printWithDelay(CYAN + "මාගේ සිනා මැවේ" + RESET);
        printWithDelay(RED + "අද රෑ වුනාවේ, හෙට එළි වුනාවේ" + RESET);
        printWithDelay(GREEN + "මිහිරේ යළි හමු වේදෝ" + RESET);
    }

    public static void printWithDelay(String text) throws InterruptedException {
        for (char ch : text.toCharArray()) {
            System.out.print(ch);
            Thread.sleep(100);  // Adjust speed (milliseconds per character)
        }
        System.out.println();  // Move to next line after printing the sentence
        Thread.sleep(800);     // Adjust delay between lines (milliseconds)
    }
}
