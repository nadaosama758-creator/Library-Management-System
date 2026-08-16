public  enum MemberShipCategory {
    STUDENT(0.25),
    STAFF(0.1),
    PUBLIC(0);
    private final double WAIVER_RATE;

    MemberShipCategory(double WAIVER_RATE) {
        this.WAIVER_RATE = WAIVER_RATE;
    }

    public double getWAIVER_RATE() {
        return WAIVER_RATE;
    }
}
