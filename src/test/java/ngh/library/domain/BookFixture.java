package ngh.library.domain;

import ngh.library.utils.EntityIdSetter;

public class BookFixture {

    public static Book book() {
        Book book = new Book("The Hobbit", "J.R.R. Tolkien");
        EntityIdSetter.setId(book);
        return book;
    }

    public static Book book(User user) {
        Book book = new Book("The Hobbit", "J.R.R. Tolkien");
        EntityIdSetter.setId(book);
        book.setBorrowedByUser(user);
        return book;
    }
}