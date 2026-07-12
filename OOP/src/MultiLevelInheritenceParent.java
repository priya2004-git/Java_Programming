public class MultiLevelInheritenceParent {

    Integer parentSavedMoney;
    Integer parentExpenses;
    Integer parentNetSavings;

    public MultiLevelInheritenceParent() {}

    public void setParentSavedMoney(Integer savedMoney) { this.parentSavedMoney = savedMoney; }
    public Integer getParentSavedMoney() { return parentSavedMoney; }

    public void setParentExpenses(Integer expenses) { this.parentExpenses = expenses; }
    public Integer getParentExpenses() { return parentExpenses; }

    public Integer getParentNetSavings(){
        if(parentNetSavings==null)return 0;
        return parentNetSavings;
    }

    public Integer calculateNetSavings() throws Exception {
        if (parentSavedMoney == null || parentExpenses == null) {
            throw new Exception("Parent values are null");
        }
        this.parentNetSavings = parentSavedMoney - parentExpenses;
        return parentNetSavings;
    }
}
