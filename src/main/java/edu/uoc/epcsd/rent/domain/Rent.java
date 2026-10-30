package edu.uoc.epcsd.rent.domain;

import edu.uoc.epcsd.rent.domain.Rent;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Date;

import jakarta.validation.constraints.NotNull;


@ToString
@Getter
@Setter
@EqualsAndHashCode
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Rent{

    @NotNull
    private Long id;

    @NotNull
    private Date fromDate;
    
    @NotNull
    private Date toDate;

    @NotNull
    private Long totalPrice;
    
    @NotNull
    private String emailUser;

    @NotNull
    private String item;
 
    @NotNull
    @Builder.Default
    private RentStatus status = RentStatus.PLANNED;
    
}
