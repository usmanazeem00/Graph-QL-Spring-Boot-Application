package com.example.demo.service;

import com.example.demo.model.Author;
import com.example.demo.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class LibraryService {
    private final Map<String, Book> books = new ConcurrentHashMap<>();
    private final Map<String, Author> authors = new ConcurrentHashMap<>();

    public LibraryService(){
        Author a1 = new Author("1", "J.K. Rowling");
        Author a2 = new Author("2", "George R.R. Martin");
        authors.put(a1.getId(), a1);
        authors.put(a2.getId(), a2);

        books.put("1", new Book("1", "Harry Potter", "1"));
        books.put("2", new Book("2", "Game of Thrones", "2"));
        books.put("3",new Book("3","Hatty","1"));

    }


    public List<Book> getAllBooks(){
        return new ArrayList<>(books.values());
    }

    public List<Author> getAllAuthors(){
        return new ArrayList<>(authors.values());
    }

    public Author getAuthorById(String id){
        return authors.get(id);
    }

    public Book getBookById(String id){
        return books.get(id);
    }

    public Book addBook(Book book) {
        books.put(book.getId(), book);
        return book;
    }

    public Author addAuthor(Author author) {
        authors.put(author.getId(), author);
        return author;
    }




}
