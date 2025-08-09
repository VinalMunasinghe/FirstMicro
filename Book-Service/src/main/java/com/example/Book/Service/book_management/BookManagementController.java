package com.example.Book.Service.book_management;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
@RequiredArgsConstructor
public class BookManagementController {

    private final BookManagementService bookManagementService;


    @GetMapping("/getAllBooks")
    public ResponseEntity<List<BookManagement>> getAllBooks() {

        log.info("STRAT_CONTROLLER_LAYER getAllBooks");

        return ResponseEntity.ok(bookManagementService.getAllBooks());

    }

}
