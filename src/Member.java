public class Member {
    private String name;
    private final String MEMBERShip_ID;
    private final MemberShipCategory memberShipCategory;
    private double balanceOwed;
    private int numberOfItemsHeld;


//>>>>>>>>>Ordinary Member<<<<<<<<<<<<<<<
    public Member(String name, String MEMBERShip_ID, MemberShipCategory memberShipCategory , double balanceOwed) {
        this.name = name;
        this.MEMBERShip_ID = MEMBERShip_ID;
        this.memberShipCategory = memberShipCategory;
        this.balanceOwed= balanceOwed;
        this.numberOfItemsHeld = 0;
    }

    //>>>>>>>>>>>>First Member<<<<<<<<<<<
    public Member(String name, String MEMBERShip_ID, MemberShipCategory memberShipType) {
        this(name,MEMBERShip_ID,memberShipType,0);
        this.numberOfItemsHeld=0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMEMBERShip_ID() {
        return MEMBERShip_ID;
    }

    public MemberShipCategory getMemberShipCategory() {
        return memberShipCategory;
    }

    public double getBalanceOwed() {
        return balanceOwed;
    }


    public int getNumberOfItemsHeld() {
        return numberOfItemsHeld;
    }
;
    public double addWaiver(double amout){
        return amout=amout*getMemberShipCategory().getWAIVER_RATE();
    }

    public boolean ChargingFine(double amount){
        if(amount<0) {                      //Because The amount may be zero When overdueDay=0 && administrative=0;
            System.out.println("The Amount Must Be Larger Than Zero. ");
            return false;
        }
        else {     //if amount is positive
            balanceOwed += amount;
            return true;
        }
        }

    public boolean payFine(double amount){
        if(amount<=0){
            System.out.println("The Amount Must Be Larger Than Zero. ");
            return false;
        }
        else if (amount>balanceOwed) {
            System.out.println("THe Amount Must Be Less Than Or Equal Balance Owed");
            return false;
        }
        if(balanceOwed-amount<0){
            System.out.println("THe Balance Can Never Become Negative. ");
            return false;
        }
        balanceOwed-=amount;
        return true;
    }

    public void RecordingBorrowing(){
        numberOfItemsHeld++;
    }

    public void RecordingReturning(){
        if(numberOfItemsHeld-1<0){
            System.out.println("The Count Of Items Currently Held Must Not Be Go Below Zero.");
            return;
        }
        numberOfItemsHeld--;
    }

    public boolean CanBorrow(){
        if(numberOfItemsHeld<3 && balanceOwed<=100)
            return true;
       // System.out.println("Sorry! You Can NOt Borrow More Than Three Items\n" +
        //        "The Balance Owed Must Be Less Than 100.");
        return false;
    }

    @Override
    public String toString() {
        return "Member{" +
                "name ='" + name + '\'' +
                ", MEMBERShip_ID ='" + MEMBERShip_ID + '\'' +
                ", memberShip Type =" + memberShipCategory +
                ", balance Owed =" + balanceOwed +
                ", number Of Items Held =" + numberOfItemsHeld +
                '}';
    }
}
