package td11;

public class Main {
    public static void main(String[] args) {
        HTMLView html = new HTMLView();

        html.makeTitle("Titre");
        html.makeSubTitle("Sous-titre");
        html.makeParagraph("Ceci est un paragraphe");

        html.beginItemize();
        html.makeItem("Interface View");
        html.makeItem("Classe DecoratorView");
        html.makeItem("Classe ColorView");
        html.makeItem("Classe HTMLView");
        html.endItemize();
    }
}

