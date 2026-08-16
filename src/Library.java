import java.util.ArrayList;
public class Library {
    private static final String LIBRARY_NAME="Bayt Al Hekma Library";
    private static double administrativeCharges=10.0;
    private int totalItemsEverCatalogued = 0;
    ArrayList<Member> members;
    ArrayList<LibraryItem> catalogue;
    private final int MAX_CAPACITY=100;
    private int counter=0;

    public Library() {
        catalogue=new ArrayList<>(MAX_CAPACITY);
        members = new ArrayList<>(MAX_CAPACITY);
    }

    public static String getLibraryName(){
        return LIBRARY_NAME;
    }
//>>>>>>>>>>>>>>>>>>>>>>>>>>>>Registering>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
    public LibraryItem FindItem(String id){
        for(LibraryItem i: catalogue){
            if(id.equals(i.getITEM_ID()))
                return i;
        }
        return null;
    }

    public boolean addItem(LibraryItem item){
        if(catalogue.size()>=MAX_CAPACITY)
            return false;

        if(FindItem(item.getITEM_ID())!=null ){
                System.out.println("This Item Is Already Exist.");
                return false;
            }
        item.setItemState(ItemStatus.AVAILABLE);
        catalogue.add(item);
        totalItemsEverCatalogued++;
        return true;
    }

    public Member FindMember(String id){
        for(Member m:members){
            if(id.equals(m.getMEMBERShip_ID()))
                return m;
        }
        return null;
    }

    public boolean addMember(Member member){
        if(members.size()>=MAX_CAPACITY)
            return false;
        if(FindMember(member.getMEMBERShip_ID())!=null){
                System.out.println("This Member Is Already Exist.");
                return false;
            }
        members.add(member);
        return true;
    }

    public void searchItemById(String id){
            for(LibraryItem i: catalogue){
                if(id.equals(i.getITEM_ID()))
                     i.Display();
            }
            System.out.println("The Item Not Found");
    }
   // >>>>>>>>>>>>>>>>>>>>>>>>>>>>Listing>>>>>>>>>>>>>>>>>>>>>>>>>

    public void listCatalogue(){
        for(LibraryItem i:catalogue){
            System.out.println("   Item "+(++counter));
            i.Display();
            System.out.println("---------------------------");
        }
    }


    public void listItemsByState(ItemStatus state){
        for(LibraryItem i:catalogue){
            if(state==i.getItemState())
                i.Display();
            System.out.println("---------------------------");

        }}


    public void listAllMembers(){
        for(Member m:members){
            System.out.println(m.toString());
            System.out.println("---------------------------");
        }
    }

    //>>>>>>>>>>>>>>>>>>>>>>>>>>Calculations<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<

    public int getItemsOnLoan(){
        int Counter=0;
        for(LibraryItem i:catalogue){
        if(i.getItemState()==ItemStatus.ON_LOAN){
            Counter++;
        }}
        return Counter;
    }

    public int getLoanRate(){
        if(catalogue.isEmpty()){
            return 0;
        }
        return (getItemsOnLoan()*100/ catalogue.size());
    }

    public double getTotalOutstanding(){
        double total=0;
        for(Member m : members){
            total+=m.getBalanceOwed();
        }
        return total;
    }

    public double getProjectedFines(int lateDays){
        double total=0;
        for(LibraryItem i:catalogue){
            if (i.getItemState() == ItemStatus.ON_LOAN) {
                total+=i.calculateBaseFine(lateDays);
        }}
        return total;
    }
    //>>>>>>>>>>>>>>>>>>>>>>>Operation>>>>>>>>>>>>>>>>>>>>>>>>

    public final void processOfLending(String itemId , String memberId){
        LibraryItem item=FindItem(itemId);
        Member member=FindMember(memberId);

        if(item==null){
            System.out.println("The Item Not Found");
            return ;
        }
        if(member==null){
            System.out.println("The Member Not Found");
            return ;
        }
        if(item.getItemState()!=ItemStatus.AVAILABLE){
            System.out.println("The Item Not Available");
            return ;
        }
        if(!member.CanBorrow()){
            System.out.println("The Member Is Not Eligible");
            return ;
        }
        item.LendToMember(member);
        System.out.println("\"Lending successful.\"");
        System.out.println("You Held "+member.getNumberOfItemsHeld()+" Items Now.");
        System.out.println("Loan Period: " + item.getLoanPeriod() + " days");
    }
    public Member FindMemberByName(String borrowerName){
        for(Member m:members){
            if(borrowerName.equals(m.getName()))
                return m;
        }
        return null;
    }


    public final void processOfReturning(String itemId,int overdueDays){
        LibraryItem item=FindItem(itemId);
        if(item==null){
            System.out.println("The Item Not Found");
            return ;
        }
        if(item.getItemState()!=ItemStatus.ON_LOAN){
            System.out.println("The Item Is Not On Loan");
            return ;
        }
        if (overdueDays < 0) {
            System.out.println("Invalid overdue days.");
            return;
        }
        if(overdueDays==0 && item.calculateBaseFine(overdueDays)==0){
            administrativeCharges=0;
        }
        String borrowerName = item.getBorrowerName();
        Member member = FindMemberByName(borrowerName);
        if (member == null) {
            System.out.println("The Borrower Is Not Found");
            return;
        }
        double baseFine = item.calculateBaseFine(overdueDays);
        double applywaiver = member.addWaiver(baseFine);
        double finalFine = baseFine - applywaiver+administrativeCharges;
        member.ChargingFine(finalFine);
        System.out.println("Base Fine: " + baseFine);
        System.out.println("Waiver: " + applywaiver);
        System.out.println("Final Fine: " + finalFine);
        System.out.println("Balance: " + member.getBalanceOwed());
        item.Returning(member);
        System.out.println("\"Returning Successfully\"");
        }

        public void attemptingRenewal(String itemId){
        LibraryItem item=FindItem(itemId);
        if(item==null){
            System.out.println("The Item Not Found");
            return ;
        }
        if(item instanceof Renewable){
            Renewable renewable=(Renewable)item;
            if(renewable.Renewal()) {
                System.out.println("\"Renewal Successful.\"");
                int remain =renewable.getRenewalLimit()-item.getRenewalCount();
                System.out.println("The Remain Renewal : "+remain);

            }
            else
                System.out.println("\"Renewal Failed.\"");
        }
        else{
            System.out.println("This Item Can Not Be Renewed.");
            return ;
        }
        }

        public double returnBalance(String id){
        Member m=FindMember(id);
        return m.getBalanceOwed();
        }

        public void Reporting(int lateDays){
            System.out.println("                \"Library Report\"               ");
            System.out.println("=================================================");
            System.out.println("Catalogue Size : "+catalogue.size());
            System.out.println("Items Ever Catalogued : "+totalItemsEverCatalogued);
            System.out.println("Items On Loan : "+getItemsOnLoan());
            System.out.println("The Loan Rate : "+getLoanRate()+"%");
            System.out.println("Total Outstanding Fines : "+getTotalOutstanding());
            System.out.println("Projected Fines : "+getProjectedFines(lateDays));
        }







}
