package model;

import java.util.Vector;

//DAO 오류 발생 시 controller에게 예외 thorws
public interface IBookDAO {

    Vector<BookDTO> getAllBook() throws Exception; // 전체 도서 정보 조회
    boolean insert(BookDTO dto)  throws Exception;
    boolean update(BookDTO dto)  throws Exception;
    boolean delete(BookDTO dto)  throws Exception;

}
