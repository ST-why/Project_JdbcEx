package view;

import Controller.Controller;
import java.util.Scanner;
import model.BookDAO;
import model.BookDTO;

public class BookInsertView {
    // Controller 클래스의 관련 메소드로 입력된 도서 정보를 전달

    Controller controller = Controller.getInstance();

    public void insert() {

        Scanner sc = new Scanner(System.in);

        String bookName, bookAuthor, bookDate ;
        int bookPrice, bookStock, pubNo, bookNo;

        System.out.println("\n*************************");
        System.out.println("도서정보 등록");
        System.out.println("***************************");

        System.out.print("도서번호 입력 : ");
        bookNo = Integer.parseInt(sc.nextLine());

        System.out.print("도서제목 입력 : ");
        bookName = sc.nextLine();

        System.out.print("도서저자 입력 : ");
        bookAuthor = sc.nextLine();

        System.out.print("도서가격 입력 : ");
        bookPrice = Integer.parseInt(sc.nextLine());

        System.out.print("발행일 입력 : ");
        bookDate = sc.nextLine();

        System.out.print("도서재고 입력 : ");
        bookStock = Integer.parseInt(sc.nextLine());

        System.out.print("출판사번호 입력 : ");
        pubNo = Integer.parseInt(sc.nextLine());

        System.out.println("***************************");
        controller.insertBook(new BookDTO(bookNo, bookName, bookAuthor, bookPrice, bookDate, bookStock, pubNo));
    }


}
