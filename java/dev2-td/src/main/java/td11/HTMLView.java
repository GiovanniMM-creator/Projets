package td11;

public class HTMLView implements BlockView {

    @Override
    public void makeTitle(String title) {
        System.out.println("<h1>" + title + "</h1>");
    }

    @Override
    public void makeSubTitle(String subtitle) {
        System.out.println("<h2>" + subtitle + "</h2>");
    }

    @Override
    public void makeItem(String sentence) {
        System.out.println("\t<li>" + sentence + "</li>");
    }

    @Override
    public void makeParagraph(String paragraph) {
        System.out.println("<p>" + paragraph + "</p>");
    }

    @Override
    public void beginItemize() {
        System.out.println("<ul>");
    }

    @Override
    public void endItemize() {
        System.out.println("</ul>");
    }
}
