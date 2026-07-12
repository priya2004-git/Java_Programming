//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    the args in main called command-line arguments where we have to initialize before the exceution start.
    public static void main(String[] args) {
//        String test=args[0];
//        System.out.println(test);

//        MyClass anime = new MyClass("Naruto","Naruto");
//        anime.printMainCharacter();


        try {
            //should not do downCasting. exceution flow like stack method calls .
            //MultiLevelInheritenceParent gc = new MultiLevelInheritenceChild2(); here you can't access the child of reference
            MultiLevelInheritenceChild2 gc = new MultiLevelInheritenceChild2();

            gc.setParentSavedMoney(10000);  // Net: 7000
            gc.setParentExpenses(3000);

            gc.setChild1SavedMoney(5000);   // Net: 4000 + 7000 = 11000
            gc.setChild1Expenses(1000);

            gc.setChild2SavedMoney(2000);   // Net: 1500 + 11000 = 12500
            gc.setChild2Expenses(500);

            // One call calculates the entire family chain automatically
            Integer finalTotal = gc.calculateNetSavings();

            System.out.println("Final Grandchild Accumulated Wealth: $" + finalTotal); // Prints 12500

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}