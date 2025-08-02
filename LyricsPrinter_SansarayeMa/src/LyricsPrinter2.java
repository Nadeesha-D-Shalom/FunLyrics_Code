public class LyricsPrinter2 {
    public static void main(String[] args) throws InterruptedException {
        String RESET = "\u001B[0m";
        String RED = "\u001B[31m";
        String GREEN = "\u001B[32m";
        String YELLOW = "\u001B[33m";
        String BLUE = "\u001B[34m";
        String PURPLE = "\u001B[35m";
        String CYAN = "\u001B[36m";

        printWithDelay(RED + "සංසාරිණී මගේ – නන්නාඳුනන්නියේ" + RESET);
        printWithDelay(GREEN + "මා මවනා හීනයේ – ඔබ ඉන්නවා වගේ" + RESET);
        printWithDelay(YELLOW + "සංසාරිණී මගේ – නන්නාඳුනන්නියේ" + RESET);
        printWithDelay(BLUE + "මා මවනා හීනයේ – ඔබ ඉන්නවා වගේ" + RESET);
//        printWithDelay(PURPLE + "මේ මල් තුරුල්ලේ ඔබ මල් කිරිල්ලී" + RESET);
//        printWithDelay(CYAN + "මාගේ සිනා මැවේ" + RESET);
//        printWithDelay(RED + "අද රෑ වුනාවේ, හෙට එළි වුනාවේ" + RESET);
//        printWithDelay(GREEN + "මිහිරේ යළි හමු වේදෝ" + RESET);
    }





    public static void printWithDelay(String text) throws InterruptedException {
        for (char ch : text.toCharArray()) {
            System.out.print(ch);
            Thread.sleep(240);  // Adjust speed (milliseconds per character)
        }
        System.out.println();  // Move to next line after printing the sentence
        Thread.sleep(10);     // Adjust delay between lines (milliseconds)
    }
}
