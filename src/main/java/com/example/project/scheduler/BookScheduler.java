package com.example.project.scheduler;

import com.example.project.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BookScheduler {

    @Autowired
    private BookRepository bookRepository;

    // Har 15 seconds ke baad check karega ke kis book ki copies 2 ya us se kam hain
   // @Scheduled(fixedRate = 15000)
    public void checkLowStockBooks() {
        var lowStockBooks = bookRepository.findAll().stream()
                .filter(book -> book.getAvailableCopies() <= 2)
                .toList();

        if (!lowStockBooks.isEmpty()) {
            System.out.println("⚠️ === LOW STOCK ALERT! Yeh books khatam hone wali hain: ===");
            for (var book : lowStockBooks) {
                System.out.println("- Book: " + book.getTitle() + " (Baqi copies: " + book.getAvailableCopies() + ")");
            }
        } else {
            System.out.println("✅ Stock status: Sabhi books ki sufficient copies mojood hain.");
        }
    }
}