package view;

import Controller.Controller;
import java.util.Scanner;


public class BookDeleteView {
    Controller controller = Controller.getInstance();
    Scanner sc = new Scanner(System.in);

    public void delete(){

        int bookNo;

        System.out.println("\n*************************");
        System.out.println("도서정보 삭제");
        System.out.println("***************************");

        BookListView bls = new BookListView();
        bls.getALlBook();

        System.out.print("삭제할 도서번호 입력 : ");
        bookNo = Integer.parseInt(sc.nextLine());
        System.out.println("***************************");

        controller.delete(bookNo);

        try{

        }catch(Exception e){

        }
    }

}
