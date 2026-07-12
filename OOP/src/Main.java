//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    the args in main called command-line arguments where we have to initialize before the exceution start.
    public static void main(String[] args) {
        String test=args[0];
        System.out.println(test);

        MyClass anime = new MyClass("Naruto","Naruto");
        anime.printMainCharacter();

    }
}