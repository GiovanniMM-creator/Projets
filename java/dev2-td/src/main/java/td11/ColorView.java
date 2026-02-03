package td11;

public class ColorView implements View{
    @Override
    public void makeTitle(String title) {
        System.out.println("\u001B[36m" + title + "\u001B[39m");
    }

    @Override
    public void makeSubTitle(String subtitle) {
        System.out.println("\u001B[34m" + subtitle);
        System.out.println("-".repeat(subtitle.length()) + "\u001B[39m");
    }

    @Override
    public void makeItem(String sentence) {
        System.out.println("\u001B[32m" + "\t* " + sentence + "\u001B[39m");
    }

    @Override
    public void makeParagraph(String paragraph) {
        System.out.println(paragraph);
    }
}
