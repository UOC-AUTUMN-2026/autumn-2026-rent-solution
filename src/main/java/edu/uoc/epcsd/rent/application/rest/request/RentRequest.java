package edu.uoc.epcsd.rent.application.rest.request;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
@AllArgsConstructor
public final class RentRequest {
    
    @NotNull
    private final Date fromDate;
    
    @NotNull
    private final Date toDate;

    @NotNull
    private final Long totalPrice;

    @NotBlank
    private final String status;

    @NotBlank
    private final String emailUser;
    
    @NotBlank
    private final String item;
	
}
