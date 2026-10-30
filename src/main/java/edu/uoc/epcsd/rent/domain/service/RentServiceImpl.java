package edu.uoc.epcsd.rent.domain.service;

import edu.uoc.epcsd.rent.domain.User;
import edu.uoc.epcsd.rent.domain.Item;
import edu.uoc.epcsd.rent.domain.ItemStatus;
import edu.uoc.epcsd.rent.domain.Rent;
import edu.uoc.epcsd.rent.domain.RentStatus;
import edu.uoc.epcsd.rent.domain.repository.RentRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class RentServiceImpl implements RentService {
    
	private final RentRepository rentRepository;

    @Value("${userService.getUserByEmail.url}")
    private String usersServiceUrl;
    
    @Value("${itemService.findRentAvailableItem.url}")
    private String itemServiceUrl;
 
    @Value("${itemService.findAllItems.url}")
    private String allItemsServiceUrl;
 
	@Override
	public Long createRent(Rent rent) {        		
		
		try {
			User user = new RestTemplate().getForEntity(usersServiceUrl, User.class, rent.getEmailUser()).getBody();
			user = Optional.ofNullable(user).orElseThrow(() -> new IllegalArgumentException("The " + rent.getEmailUser() + " user does not exist!"));
		} catch (HttpClientErrorException.NotFound ex) {
			throw new IllegalArgumentException("The " + rent.getEmailUser() + " user does not exist!", ex);
		}
 		
		try {
			Item item = new RestTemplate().getForEntity(itemServiceUrl, Item.class, rent.getItem()).getBody();
			item = Optional.ofNullable(item).orElseThrow(() -> new IllegalArgumentException("The " + rent.getItem() + " item does not exist!"));
		} catch (HttpClientErrorException.NotFound ex) {
			throw new IllegalArgumentException("The " + rent.getItem() + " item does not exist!", ex);
		}
        
		rent.setStatus(RentStatus.PLANNED);
	    return rentRepository.createRent(rent);

	}

	@Override
	public Long updateRent(Long rentId, Date fromDate, Date toDate, Long totalPrice, String emailUser, String itemNew) {
        Rent rent = rentRepository
                .getRent(rentId)
                .orElseThrow(() -> new IllegalArgumentException("The "+rentId+"th rent does not exist!"));

		try {
			User user = new RestTemplate().getForEntity(usersServiceUrl, User.class, emailUser).getBody();
			user = Optional.ofNullable(user).orElseThrow(() -> new IllegalArgumentException("The " + emailUser + " user does not exist!"));
		} catch (HttpClientErrorException.NotFound ex) {
			throw new IllegalArgumentException("The " + emailUser + " user does not exist!", ex);
		}
		try {
			Item item = new RestTemplate().getForEntity(itemServiceUrl, Item.class, itemNew).getBody();
			item = Optional.ofNullable(item).orElseThrow(() -> new IllegalArgumentException("The " + itemNew + " item does not exist!"));
		} catch (HttpClientErrorException.NotFound ex) {
			throw new IllegalArgumentException("The " + itemNew + " item does not exist!", ex);
		}
       		
        rent.setFromDate(fromDate);        
        rent.setToDate(toDate);
        rent.setTotalPrice(totalPrice);
        rent.setEmailUser(emailUser);
        rent.setItem(itemNew);
        
        return rentRepository.updateRent(rent);
	}

	@Override
	public Long processReturnRent(Long rentId) {
        Rent rent = rentRepository
                .getRent(rentId)
                .orElseThrow(() -> new IllegalArgumentException("The "+rentId+"th rent does not exist!"));
        
        if (!rent.getStatus().equals(RentStatus.PLANNED)) {
            throw new IllegalArgumentException("The rent " +rentId+" is " +rent.getStatus()+ " !");
        }
        
        rent.setStatus(RentStatus.RETURNED);        
        
        return rentRepository.processReturnRent(rent);
	}

	@Override
	public Long cancelRent(Long rentId) {
        Rent rent = rentRepository
                .getRent(rentId)
                .orElseThrow(() -> new IllegalArgumentException("The "+rentId+"th rent does not exist!"));
        
        if (!rent.getStatus().equals(RentStatus.PLANNED)) {
            throw new IllegalArgumentException("The rent " +rentId+" is " +rent.getStatus()+ " !");
        }
        
        rent.setStatus(RentStatus.CANCELED);        
        
        return rentRepository.processReturnRent(rent);
	}

	@Override
	public List<Rent> findRentsByUser(String userEmail) {
        return rentRepository.findRentsByUser(userEmail);
	}

	@Override
	public List<Rent> findAllRents() {
        return rentRepository.findAllRents();
	}

	@Override
	public Optional<Rent> findRentById(Long rentId) {
    	return Optional.of(rentRepository.getRent(rentId).orElseThrow(() -> new IllegalArgumentException("The "+rentId+"th course does not exist!")));
	}

	@Override
	public List<Item> findRentAvailableItems() {
		List<Item> items = new RestTemplate().exchange(allItemsServiceUrl, HttpMethod.GET, null,new ParameterizedTypeReference<List<Item>>() {}).getBody();
        List<Item> availableItems = new ArrayList<>();
        
		for (Item item : items) {
			if(item.getStatus() == ItemStatus.OPERATIONAL){
				availableItems.add(item);
			}
		}	
		
		return availableItems;
	}
	
}
