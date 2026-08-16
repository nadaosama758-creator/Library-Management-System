import java.util.ArrayList;
import java.util.Scanner;
import java.util.Locale;
public class Main {
    static Scanner input = new Scanner(System.in).useLocale(Locale.US);

    public static void main(String[] args) {
        Library library = new Library();
        fillLibrary(library);
        int choice;
        do {
            printMenu();
            System.out.println("----------------------------");
            System.out.println("Please Enter Your Choice : ");
            choice = input.nextInt();
            switch (choice) {
                case 1 -> library.listCatalogue();
                case 2 -> {
                    input.nextLine();
                    System.out.println("Enter Name : ");
                    String name = input.nextLine();
                    System.out.println("Enter Id : ");
                    String id = input.nextLine();
                    MemberShipCategory memberShipCategory = memberCategoryMenu();
                    if(library.addMember(new Member(name, id, memberShipCategory))){
                        System.out.println("Member with Id "+id+" Is Registered Successfully.");
                    }
                }
                case 3 -> {
                    input.nextLine();
                    System.out.println("Enter Item Id : ");
                    String itemId = input.nextLine();
                    System.out.println("Enter Member Id : ");
                    String memberId = input.nextLine();
                    library.processOfLending(itemId, memberId);
                }
                case 4 -> {
                    input.nextLine();
                    System.out.println("Enter Item Id : ");
                    String itemId = input.nextLine();
                    System.out.println("How Many Days Overdue : ");
                    int overdueDays = input.nextInt();
                    library.processOfReturning(itemId, overdueDays);
                }
                case 5 -> {
                    input.nextLine();
                    System.out.println("Enter Item Id : ");
                    String itemId = input.nextLine();
                    library.attemptingRenewal(itemId);
                }
                case 6 -> {
                    input.nextLine();
                    System.out.println("Enter Item Id : ");
                    String itemId = input.nextLine();
                    library.searchItemById(itemId);
                }
                case 7 -> {
                    input.nextLine();
                    ItemStatus itemstatus = itemStatusMenu();
                    library.listItemsByState(itemstatus);
                }
                case 8 -> {
                    input.nextLine();
                    System.out.println("Enter Member Id : ");
                    String memberId = input.nextLine();
                    Member member = library.FindMember(memberId);
                    if (member == null) {
                        System.out.println("The Member Not Found");
                        break;
                    }
                    System.out.println("Enter Payment Amount : ");
                    double amount = input.nextDouble();
                    if (member.payFine(amount)) {
                        System.out.println("Payment Successful");
                        System.out.println("New Balance: " + member.getBalanceOwed());
                    }
                    else {
                        System.out.println("Payment Failed");
                    }
                }
                case 9 -> library.listAllMembers();
                case 10 -> library.Reporting(5);
                case 0 -> {
                    System.out.println("\n======================================");
                    System.out.println("   Library System Closed Successfully");
                    System.out.println("   Thank you for using our system!");
                    System.out.println("======================================");
                }
                default -> {
                    System.out.println("Your Choice Is Not Available. ");
                }
            }

        } while (choice != 0);
    }


        public static void fillLibrary (Library library){

            library.addItem(new BookItem("B001", "Clean Code", "Robert C. Martin", 464));
            library.addItem(new BookItem("B002", "Java Basics", "John Smith", 350));

            library.addItem(new MagazineItem("M001", "National Geographic", 125));
            library.addItem(new MagazineItem("M002", "TIME", 48));

            library.addItem(new DVDItem("D001", "Inception", 148));
            library.addItem(new DVDItem("D002", "The Dark Knight", 152));

            library.addMember(new Member("nada osama", "102030", MemberShipCategory.STUDENT));
            library.addMember(new Member("Ahmed ali", "405060", MemberShipCategory.STAFF));
            library.addMember(new Member("Menna khaled", "708090", MemberShipCategory.PUBLIC));
        }
        public static void printMenu () {
            System.out.println("============================================");
            System.out.println("\"" + Library.getLibraryName() + "\"");
            System.out.println("============================================");
            System.out.println("( 1 ) View Catalogue ");
            System.out.println("( 2 ) Register Member ");
            System.out.println("( 3 ) Borrow Item ");
            System.out.println("( 4 ) Return Item ");
            System.out.println("( 5 ) Renew Loan");
            System.out.println("( 6 ) Search Item By ID ");
            System.out.println("( 7 ) View Items By Status ");
            System.out.println("( 8 ) Pay Outstanding Fines ");
            System.out.println("( 9 ) View All Members ");
            System.out.println("( 10) Library Report  ");
            System.out.println("( 0 ) Exit ");
        }

        public static void showMemberCategories () {
            System.out.println("Categories : ");
            System.out.println("******************");
            System.out.println("1) Student ");
            System.out.println("2) Staff  ");
            System.out.println("3) Public ");
        }
        public static MemberShipCategory memberCategoryMenu () {
            int categoryChoice;
            MemberShipCategory membercategory = null;
            boolean check = true;
            while (check) {
                showMemberCategories();
                System.out.println("Enter Category : ");
                categoryChoice = input.nextInt();
                switch (categoryChoice) {
                    case 1 -> {
                        membercategory = MemberShipCategory.STUDENT;
                        check = false;
                    }
                    case 2 -> {
                        membercategory = MemberShipCategory.STAFF;
                        check = false;
                    }
                    case 3 -> {
                        membercategory = MemberShipCategory.PUBLIC;
                        check = false;
                    }
                    default -> {
                        System.out.println("Your Choice Is Not Available.");
                    }
                }
            }
            return membercategory;
        }

        public static void showItemStatus () {
            System.out.println("Item Status : ");
            System.out.println("******************");
            System.out.println("1) Available ");
            System.out.println("2) On Loan  ");
            System.out.println("3) Reserved ");
            System.out.println("4) Lost ");
        }
        public static ItemStatus itemStatusMenu () {
            int status;
            ItemStatus itemStatus = null;
            boolean check = true;
            while (check) {
                showItemStatus();
                System.out.println("Enter Status : ");
                status = input.nextInt();
                switch (status) {
                    case 1 -> {
                        itemStatus = ItemStatus.AVAILABLE;
                        check = false;
                    }
                    case 2 -> {
                        itemStatus = ItemStatus.ON_LOAN;
                        check = false;
                    }
                    case 3 -> {
                        itemStatus = ItemStatus.RESERVED;
                        check = false;
                    }
                    case 4 -> {
                        itemStatus = ItemStatus.LOST;
                        check = false;
                    }
                    default -> {
                        System.out.println("Your Choice Is Not Available.");
                    }
                }
            }
            return itemStatus;
        }



}