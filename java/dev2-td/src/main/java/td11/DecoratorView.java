package td11;

public class DecoratorView implements View{
    @Override
    public void makeTitle(String title) {
        String border = "+" + "-".repeat(title.length() + 2) + "+";
        System.out.println(border);
        System.out.println("| " + title + " |");
        System.out.println(border);
    }

    @Override
    public void makeSubTitle(String subtitle) {
        System.out.println(subtitle);
        System.out.println("-".repeat(subtitle.length()));
    }

    @Override
    public void makeItem(String sentence) {
        System.out.println("\t* " + sentence);
    }

    @Override
    public void makeParagraph(String paragraph) {
        System.out.println("\n" + paragraph + "\n");
    }
}
