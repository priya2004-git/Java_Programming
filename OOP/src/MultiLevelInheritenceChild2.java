public class MultiLevelInheritenceChild2 extends MultiLevelInheritenceChild1{
    Integer child2SavedMoney;
    Integer child2Expenses;
    Integer child2NetSavings;

    public MultiLevelInheritenceChild2() {
       // super();
    }

    public void setChild2SavedMoney(Integer child2savedMoney) { this.child2SavedMoney = child2savedMoney; }
    public Integer getChild2SavedMoney() { return child2SavedMoney; }

    public void setChild2Expenses(Integer expenses) { this.child2Expenses = expenses; }
    public Integer getChild2Expenses() { return child2Expenses; }

    public Integer calculateNetSavings() throws Exception {
        if ( child2SavedMoney == null ||  child2Expenses == null) {
            throw new Exception("Parent values are null");
        }
        super.calculateNetSavings();
        this. child2NetSavings =  child2SavedMoney -  child2Expenses + child1NetSavings;
        return child2NetSavings;
    }
}
