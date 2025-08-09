package com.example.Book.Service.book_management;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookManagementRepository extends JpaRepository <BookManagement, Long> {
}
