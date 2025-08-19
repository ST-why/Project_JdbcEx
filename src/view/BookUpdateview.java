package view;

import Controller.Controller;
import java.util.Scanner;
import model.BookDTO;

public class BookUpdateview {
    Controller controller = Controller.getInstance();
    Scanner sc = new Scanner(System.in);

    public void updateBook() {
        String bookName, bookAuthor, bookDate;
        int bookPrice, bookStock, pubNo, bookNo;

        System.out.println("\n*************************");
        System.out.println("도서정보 수정");
        System.out.println("***************************");

        // 전체 도서 출력 후 수정 정보 확인
        BookListView bls = new BookListView();
        bls.getALlBook();

        System.out.print("도서번호 입력 : ");
        bookNo = sc.nextInt();
        sc.nextLine();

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
        pubNo = sc.nextInt();
        sc.nextLine();

        System.out.println("***************************");

        controller.update(new BookDTO(bookNo, bookName, bookAuthor, bookPrice, bookDate, bookStock,
            pubNo));

    }
}

