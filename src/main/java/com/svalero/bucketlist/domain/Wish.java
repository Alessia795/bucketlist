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
@Entity(name = "wish")
@Table(name = "wishes")
public class Wish {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotNull(message = "Name required")
    @NotBlank(message = "Name cannot be empty")
    private String name;
    @Column
    @Enumerated(EnumType.STRING)
    @NotNull(message = "Category required")
    private Category category;
    @Column
    @Enumerated(EnumType.STRING)
    private Status status;
    @Column
    @Positive
    private  Float estimatedPrice;
    @Column
    @FutureOrPresent
    private LocalDate targetDate;

    public enum Category {
        TRAVEL,
        FOOD,
        ADVENTURE,
        LEARNING
    }

    public enum Status {
        PENDING,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }
}
