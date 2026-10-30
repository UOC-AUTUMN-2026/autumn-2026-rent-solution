package edu.uoc.epcsd.rent.domain.repository;

import edu.uoc.epcsd.rent.domain.Rent;

import java.util.List;
import java.util.Optional;

public interface RentRepository {

    Long createRent(Rent rent);    
    Long updateRent(Rent rent);	
	Long processReturnRent(Rent rent);
	Long cancelRent(Rent rent);
	List<Rent> findRentsByUser(String userEmail);	
	List<Rent> findAllRents();	
	Optional<Rent> getRent(Long rentId);
}
