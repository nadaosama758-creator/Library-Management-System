public class DVDItem extends LibraryItem{
    private int runTime;
    private final double FINE_PER_LATE_DAY;
    public DVDItem(String ITEM_ID, String itemTitle, int runTime) {
        super(ITEM_ID, itemTitle);
        this.runTime = runTime;
        this.FINE_PER_LATE_DAY=15.0;
    }

    public int getRunTime() {
        return runTime;
    }

    public void setRunTime(int runTime) {
        this.runTime = runTime;
    }

    public double getFINE_PER_LATE_DAY() {
        return FINE_PER_LATE_DAY;
    }

    @Override
    public String ItemCategory() {
        return "DVD";
    }

    @Override
    public double calculateBaseFine(int daysLate) {
        return daysLate*FINE_PER_LATE_DAY;
    }

    @Override
    public int getLoanPeriod() {
        return 3;
    }
}
