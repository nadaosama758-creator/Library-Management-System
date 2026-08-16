import com.sun.source.doctree.SystemPropertyTree;

public class BookItem extends LibraryItem implements Renewable{
    private String authorName;
    private int pageCount;
    private final double FINE_PER_LATE_DAY;

    public BookItem(String ITEM_ID, String itemTitle,
                    String authorName, int pageCount) {
        super(ITEM_ID, itemTitle);
        this.authorName = authorName;
        this.pageCount = pageCount;
        this.FINE_PER_LATE_DAY=5.0;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public double getFINE_PER_LATE_DAY() {
        return FINE_PER_LATE_DAY;
    }

    @Override
    public double calculateBaseFine(int daysLate) {
            return daysLate * FINE_PER_LATE_DAY;
    }

    @Override
    public int getLoanPeriod() {
        return 14;
    }


    public String ItemCategory(){
        return "Book";
    }


    @Override
    public int getRenewalLimit() {
        return 2;
    }

    public boolean Renewal(){
        if(getItemState()==ItemStatus.ON_LOAN  && getRenewalCount()<getRenewalLimit()){
            increaseRenewalCount();
            return true;
        }
        return false;
    }
}
