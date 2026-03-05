package Repository;

import model.AvailableBooks;

import java.util.ArrayList;
import java.util.Iterator;

public class AvailabeBooksRepo {
    private ArrayList<AvailableBooks> availableBooks = new ArrayList<>();

    public void addAvailableBooks(AvailableBooks ab){
        availableBooks.add(ab);
    }

    public void deleteAvailableBooks(AvailableBooks ab){

        availableBooks.remove(ab);
    }

    public String getCopyId(String bookId){

        Iterator<AvailableBooks> iterator = availableBooks.iterator();

        while(iterator.hasNext()){
            AvailableBooks ab = iterator.next();

            if(ab.getBookId().equalsIgnoreCase(bookId)){
                String cid = ab.getCopyId();
                iterator.remove();
                return cid;
            }
        }

        return null;
    }

}
