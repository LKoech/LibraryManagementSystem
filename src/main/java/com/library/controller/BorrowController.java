package com.library.controller;

import com.library.model.BorrowRecord;
import com.library.service.BorrowService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping
    public ResponseEntity<BorrowRecord> borrowBook(
            @RequestParam Long bookId,
            @RequestParam Long memberId) {
        return new ResponseEntity<>(borrowService.borrowBook(bookId, memberId), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/return")
    public BorrowRecord returnBook(@PathVariable Long id) {
        return borrowService.returnBook(id);
    }

    @GetMapping
    public List<BorrowRecord> getAllRecords() {
        return borrowService.getAllRecords();
    }

    @GetMapping("/member/{memberId}")
    public List<BorrowRecord> getRecordsByMember(@PathVariable Long memberId) {
        return borrowService.getRecordsByMember(memberId);
    }

    @GetMapping("/overdue")
    public List<BorrowRecord> getOverdueRecords() {
        return borrowService.getOverdueRecords();
    }
}
