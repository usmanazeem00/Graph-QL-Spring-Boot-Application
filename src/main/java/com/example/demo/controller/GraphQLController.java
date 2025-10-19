package com.example.demo.controller;

import com.example.demo.model.Author;
import com.example.demo.model.Book;
import com.example.demo.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class GraphQLController {

    @Autowired
    private LibraryService libraryService;


    @QueryMapping
    public List<Book> books() {
        return libraryService.getAllBooks();
    }

    @QueryMapping
    public Book bookById(@Argument String id) {
        return libraryService.getBookById(id);
    }

    @QueryMapping
    public List<Author> authors() {
        return libraryService.getAllAuthors();
    }

    @SchemaMapping
    public Author author(Book book) {
        return libraryService.getAuthorById(book.getAuthorId());
    }

    @SchemaMapping
    public List<Book> books(Author author) {
        return libraryService.getAllBooks().stream()
                .filter(b -> b.getAuthorId().equals(author.getId()))
                .toList();
    }

    @MutationMapping
    public Book addBook(@Argument String id, @Argument String title, @Argument String authorId) {
        return libraryService.addBook(new Book(id, title, authorId));
    }

    @MutationMapping
    public Author addAuthor(@Argument String id, @Argument String name) {
        return libraryService.addAuthor(new Author(id, name));
    }
}
