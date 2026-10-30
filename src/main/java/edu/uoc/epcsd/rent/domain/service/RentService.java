package edu.uoc.epcsd.rent.domain.service;

import edu.uoc.epcsd.rent.domain.Item;
import edu.uoc.epcsd.rent.domain.Rent;

import java.util.Date;

import java.util.List;
import java.util.Optional;

public interface RentService {

    Long createRent(Rent rent);    
    Long updateRent(Long rentId, Date from, Date to, Long totalPrice, String user, String item);	
	Long processReturnRent(Long rentId);
	Long cancelRent(Long rentId);
	List<Rent> findRentsByUser(String userEmail);	
	List<Rent> findAllRents();	
	Optional<Rent> findRentById(Long rentId);
	List<Item> findRentAvailableItems();

}
