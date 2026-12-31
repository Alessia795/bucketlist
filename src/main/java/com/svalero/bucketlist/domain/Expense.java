package com.svalero.bucketlist.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "expense")
@Table(name = "expenses")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotNull(message = "The concept cannot be null")
    @NotBlank(message = "The concept cannot be empty")
    private String concept;
    @Column
    @PastOrPresent
    private LocalDate expenseDate;
    @Column
    @NotNull
    @Positive
    private Float price;
    @Column
    @Positive
    private Integer quantity = 1;
    @Column
    @Size(min = 3, max = 3)
    private String currency = "EUR";
    @Column
    private Boolean paid;
}
