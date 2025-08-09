package com.example.Book.Service.book_management;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class BookManagementServiceImpl implements BookManagementService{

    private final BookManagementRepository bookManagementRepository;

    @Override
    public List<BookManagement> getAllBooks () {

        log.info("START_SERVICE_LAYER getAllBooks");

        List<BookManagement>  allBooks = bookManagementRepository.findAll();

        return allBooks;


    }
}
