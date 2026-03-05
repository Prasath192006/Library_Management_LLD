import Service.BookService;
import Service.MemberService;
import model.Book;
import model.Members;

import java.util.Scanner;

import Repository.AvailabeBooksRepo;
import Repository.BookRepo;
import Repository.BooksMembersRepo;
import Repository.MemberRepo;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AvailabeBooksRepo availableBooksRepo = new AvailabeBooksRepo();
        BookRepo bookRepo = new BookRepo(availableBooksRepo);
        MemberRepo memberRepo = new MemberRepo();
        BooksMembersRepo booksMembersRepo = new BooksMembersRepo(bookRepo, memberRepo);
        
      
        MemberService memberService = new MemberService(memberRepo, booksMembersRepo);
        BookService bookService = new BookService( availableBooksRepo, bookRepo, memberRepo,  booksMembersRepo,memberService);
        while (true) {
            System.out.println("\n========= Library Management System =========");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Member Report");
            System.out.println("7. Book Report");
            System.out.println("8. Top Borrowers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: //Add book
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Number of Copies: ");
                    int copies = sc.nextInt();
                    sc.nextLine();
                    bookService.addBook(new Book(title, author, copies));
                    System.out.println("Book added successfully!");
                    break;

                case 2:  // Add member
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    memberService.addMember(new Members(name));
                    System.out.println("Member registered successfully!");
                    break;

                case 3: // Borrow Book
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String borrowTitle = sc.nextLine();
                    String borrowResult = bookService.purchaseBook(memberId, borrowTitle);
                    System.out.println(borrowResult);
                    break;

                case 4: //Return Book
                    System.out.print("Enter Member ID: ");
                    String retMemberId = sc.nextLine();
                    System.out.print("Enter Book ID: ");
                    String retBookId = sc.nextLine();
                    System.out.print("Enter Copy ID: ");
                    String retCopyId = sc.nextLine();
                    bookService.returnBook(retMemberId, retCopyId, retBookId);
                    break;

                case 5: // Search Book
                    System.out.print("Enter keyword (title or author): ");
                    String keyword = sc.nextLine();
                    bookService.searchBook(keyword);
                    break;

                case 6: //Member report
                    System.out.print("Enter Member ID: ");
                    String reportMemberId = sc.nextLine();
                    memberService.memberReport(reportMemberId);
                    break;

                case 7: //Book report
                    System.out.print("Enter Book ID: ");
                    String reportBookId = sc.nextLine();
                    bookService.bookReport(reportBookId);
                    break;

                case 8: //Top Borrowers
                    memberService.topBorrowers();
                    break;

                case 0:
                    System.out.println("Thank you! Goodbye.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter a number between 0-8.");
            }
        }
    }
}