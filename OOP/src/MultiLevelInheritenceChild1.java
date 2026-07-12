public class MultiLevelInheritenceChild1 extends MultiLevelInheritenceParent{
    Integer child1SavedMoney;
    Integer child1Expenses;
    Integer child1NetSavings;

    public MultiLevelInheritenceChild1() {
        //super();

    }

    public void setChild1SavedMoney(Integer child1savedMoney) { this.child1SavedMoney = child1savedMoney; }
    public Integer getChild1SavedMoney() { return child1SavedMoney; }

    public void setChild1Expenses(Integer expenses) { this.child1Expenses = expenses; }
    public Integer getChild1Expenses() { return child1Expenses; }

    public Integer getChild1NetSavings(){return child1NetSavings;}


    public Integer calculateNetSavings() throws Exception {
        if ( child1SavedMoney == null ||  child1Expenses == null) {
            throw new Exception("Parent values are null");
        }
        super.calculateNetSavings();
        this. child1NetSavings =  child1SavedMoney -  child1Expenses + parentNetSavings;
        return child1NetSavings;
    }
}
