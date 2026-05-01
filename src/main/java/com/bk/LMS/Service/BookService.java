package com.bk.LMS.Service;

import com.bk.LMS.Model.Book;
import com.bk.LMS.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

@Autowired
private BookRepository bookRepository;

public List<Book> fetchingBooks(){
    return bookRepository.findAll();
}
}
