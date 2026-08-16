public abstract class LibraryItem {
    private final String ITEM_ID;
    private final String itemTitle;
    private ItemStatus itemState;

    private String borrowerName;
    private int renewalCount=0;

    public LibraryItem(String ITEM_ID, String itemTitle) {
        this.ITEM_ID = ITEM_ID;
        this.itemTitle = itemTitle;
    }

    public LibraryItem(String ITEM_ID, String itemTitle, ItemStatus itemState,
                       String borrowerName, int renewalCount) {
        this(ITEM_ID,itemTitle);
        this.itemState = itemState;
        this.borrowerName = borrowerName;
        this.renewalCount = renewalCount;
    }

    public String getITEM_ID() {
        return ITEM_ID;
    }

    public String getItemTitle() {
        return itemTitle;
    }

    public ItemStatus getItemState() {
        return itemState;
    }

    public void setItemState(ItemStatus itemState) {
        this.itemState = itemState;
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        this.borrowerName = borrowerName;
    }

    public int getRenewalCount() {
        return renewalCount;
    }

    public void setRenewalCount(int renewalCount) {
        this.renewalCount = renewalCount;
    }

    public abstract double calculateBaseFine(int daysLate);
    public abstract int getLoanPeriod();
    public abstract String ItemCategory();


    public boolean MarkReserved() {
        if (itemState == ItemStatus.AVAILABLE){
            itemState = ItemStatus.RESERVED;
        return true;
    }
        return false;
    }

    public boolean MarkLost(){
        if(itemState==ItemStatus.AVAILABLE){
            itemState=ItemStatus.LOST;
            return true;
        }
        return false;
    }

    public  boolean LendToMember(Member member){
        if(itemState!=ItemStatus.AVAILABLE){
            System.out.println("The Item Is Not Available, You Can Not Borrow it Now");
            return false;
        }
        else{ //if item available
            itemState=ItemStatus.ON_LOAN;
            renewalCount=0;
            borrowerName=member.getName();
            member.RecordingBorrowing();
            return true;
        }
    }

    public final  boolean Returning(Member member) {
        if (itemState == ItemStatus.AVAILABLE) {
            System.out.println("The Item Is Already Available");
            return false;
        }
        else { //item is on loan
            itemState = ItemStatus.AVAILABLE;
            borrowerName = null;
            renewalCount=0;
            member.RecordingReturning();
            return true;
        }
    }

    public int increaseRenewalCount(){
        return renewalCount++;
    }


    public void Display(){
        System.out.println("ID : "+ITEM_ID);
        System.out.println("Category : "+ItemCategory());
        System.out.println("Title : "+itemTitle);
        System.out.println("State : "+itemState);
        System.out.println("Borrower Name : "+borrowerName);
        System.out.println("Loan Period : "+getLoanPeriod());
        System.out.println("Fine For Ona Day Overdue : "+calculateBaseFine(1));

    }

}




