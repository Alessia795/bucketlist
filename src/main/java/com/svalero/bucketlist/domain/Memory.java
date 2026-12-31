package com.svalero.bucketlist.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity(name = "memory")
@Table(name = "memories")
public class Memory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    @NotNull
    private String note;
    @Column
    @NotNull
    @PastOrPresent
    private LocalDate capturedDay;
    @Column
    private String urlPicture;
    @Column
    @Min(0)
    @Max(5)
    private Integer rating;
    @Column
    private Boolean wouldRepeat;
}
