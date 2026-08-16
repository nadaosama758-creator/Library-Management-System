public class MagazineItem extends LibraryItem implements Renewable{
    private int issueNumber;
    private final double FINE_PER_LATE_DAY;

    public MagazineItem(String ITEM_ID, String itemTitle,
                        int issueNumber) {
        super(ITEM_ID, itemTitle);
        this.issueNumber = issueNumber;
        this.FINE_PER_LATE_DAY=3.0;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public double getFINE_PER_LATE_DAY() {
        return FINE_PER_LATE_DAY;
    }

    @Override
    public String ItemCategory() {
        return "Magazine";
    }

    @Override
    public double calculateBaseFine(int daysLate) {
        return Math.min(daysLate*FINE_PER_LATE_DAY,30.0);
    }

    @Override
    public int getLoanPeriod() {
        return 7;
    }


    @Override
    public int getRenewalLimit() {
        return 1;
    }

    @Override
    public boolean Renewal(){
            if(getItemState()==ItemStatus.ON_LOAN  && getRenewalCount()<getRenewalLimit()){
                increaseRenewalCount();
                return true;
            }
        return false;
        }

}
