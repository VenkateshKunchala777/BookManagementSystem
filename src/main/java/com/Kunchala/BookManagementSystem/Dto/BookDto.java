package com.Kunchala.BookManagementSystem.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookDto {
    private Long id;
    @NotBlank(message="bookName is mandatory field..it can't be empty.")
    private String bookName;
    @NotBlank(message = "author can't be null")
    private String author;
    @Past(message = "published date should be past only...")
    private LocalDate publishedDate;
    @Positive(message = "Price can't be negative")
    private int price;
}
