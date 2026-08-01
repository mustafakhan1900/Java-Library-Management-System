import java.util.Scanner;
public class Borrowing
{
    public static void main(String[] args) {
        char r;
        do{

        System.out.println("Press 1 to add Books/Magazine");
        System.out.println("Press 2 to issue books/Magazine");
        System.out.println("Press 3 to return a Book/Magazine");
        System.out.println("Press 4 to enter complete issue detail");
        System.out.println("Press 5 to exit");
        Scanner obj1 = new Scanner(System.in);
        System.out.println("Enter Any number B/W 1-5");
        int a = obj1.nextInt();
        switch(a)
        {
            case 1:
                Library aa= new Library();
                aa.add();
                break;
            case 2:
                Library bb= new Library();
                bb.iss();
                break;
            case 3:
                Library cc= new Library();
                cc.ret();
                break;
            case 4:
                Library dd= new Library();
                dd.detail();
                break;
            case 5:
                Library ee= new Library();
                ee.exit();
                break;
                default:
                    System.out.println("Invalid Number");
        }
            System.out.println("You Want to Select next Option? Y/N");
                    r=obj1.next().charAt(0);
        }
            while(r=='y'||r=='Y');
            if(r=='n'||r=='N'){
                Library z= new Library();
                z.exit();
            }

    }
}
class Library
{
    static String str;static float id;static String date;static int booksno;static String datereturn;

    void add()
    {
        System.out.println("Enter Book/Magazine Name , Price & Book_no/Magazine_no");
        Scanner obj2= new Scanner(System.in);
        String str = obj2.nextLine();
        int price= obj2.nextInt();
        int bookno = obj2.nextInt();
        System.out.println("Your Detail is : " + str +" , "+ price + "Rs" +" , No."+ bookno);
    }
    void iss()
    {
        Scanner obj3 = new Scanner(System.in);
        System.out.println("Enter Book/Magazine Name");
        str = obj3.nextLine();
        System.out.println("Enter Book_ID/Magazine_no");
        id = obj3.nextFloat();
        obj3.nextLine();
        System.out.println("Enter Issue Date: day/month/year");
        int day = obj3.nextInt();
        int month = obj3.nextInt();
        int year = obj3.nextInt();
        date= day+"/"+month+"/"+year;
        System.out.println("Enter total number of books issued");
        booksno= obj3.nextInt();
        obj3.nextLine();
        System.out.println("Enter return Date: day/month/year");
        int day1 = obj3.nextInt();
        int month2 = obj3.nextInt();
        int year3 = obj3.nextInt();
        datereturn= day1+"/"+month2+"/"+year3;
    }
    int getid()
    {
        return (int)id;
    }
    void ret()
    {
        System.out.println("Enter Student Name & Book_ID/Magazine_no");
        Scanner c = new Scanner(System.in);
        String name = c.nextLine();
        int bookid = c.nextInt();
        if(id==bookid){
            System.out.println("Total Details");
            System.out.println("Book/Magazine Name ::" + Library.str);
            System.out.println("Book/Magazine ID ::" + Library.id);
            System.out.println("Issue Date ::" + Library.date);
            System.out.println("Enter total number of Books/magazine issued ::" + Library.booksno);
            System.out.println("Book.Magazine return date ::" + Library.datereturn);
        }
        else{
            System.out.println("Wrong ID , Please Enter Correct ID of Book/Magazine");
        }
    }
    void detail()
    {
        System.out.println("Book/Magazine Name ::" + Library.str);
        System.out.println("Book/Magazine ID ::" + Library.id);
        System.out.println("Issue Date ::" + Library.date);
        System.out.println("Enter total number of Books/Magazine issued ::" + Library.booksno);
        System.out.println("Book/Magazine return date ::" + Library.datereturn);
    }
    void exit()
    {
        System.exit(0);
    }
}   