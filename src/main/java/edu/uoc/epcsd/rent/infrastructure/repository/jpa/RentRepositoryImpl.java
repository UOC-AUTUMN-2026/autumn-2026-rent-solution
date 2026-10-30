package edu.uoc.epcsd.rent.infrastructure.repository.jpa;

import edu.uoc.epcsd.rent.domain.Rent;
import edu.uoc.epcsd.rent.domain.repository.RentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
public class RentRepositoryImpl implements RentRepository {

    private final SpringDataRentRepository jpaRentRepository;

	@Override
	public Long createRent(Rent rent) {
		RentEntity rentEntity = RentEntity.fromDomain(rent);
        rentEntity.setEmailUser(rent.getEmailUser());
        rentEntity.setItem(rent.getItem());
        rentEntity.setStatus(rent.getStatus());
        
        return jpaRentRepository.save(rentEntity).getId(); 
	}

	@Override
	public Long updateRent(Rent rent) {
		RentEntity rentEntity = jpaRentRepository.findRentById(rent.getId()).orElseThrow(IllegalArgumentException::new);
        
        rentEntity.setEmailUser(rent.getEmailUser());        
        rentEntity.setItem(rent.getItem());        
        rentEntity.setFromDate(rent.getFromDate());        
        rentEntity.setToDate(rent.getToDate());        
        rentEntity.setTotalPrice(rent.getTotalPrice());        
       
        return jpaRentRepository.save(rentEntity).getId(); 
	}

	@Override
	public Long processReturnRent(Rent rent) {
        RentEntity rentEntity = jpaRentRepository.findRentById(rent.getId()).orElseThrow(IllegalArgumentException::new);       
        rentEntity.setStatus(rent.getStatus());    
        
        return jpaRentRepository.save(rentEntity).getId(); 
	}

	@Override
	public Long cancelRent(Rent rent) {
        RentEntity rentEntity = jpaRentRepository.findRentById(rent.getId()).orElseThrow(IllegalArgumentException::new);       
        rentEntity.setStatus(rent.getStatus());    
        
        return jpaRentRepository.save(rentEntity).getId(); 
	}

	@Override
	public List<Rent> findRentsByUser(String userEmail) {
        return jpaRentRepository.findRentsByEmailUser(userEmail).stream().map(RentEntity::toDomain).collect(Collectors.toList());
	}

	@Override
	public List<Rent> findAllRents() {
        return jpaRentRepository.findAll().stream().map(RentEntity::toDomain).collect(Collectors.toList());
	}

	@Override
	public Optional<Rent> getRent(Long id) {
        return jpaRentRepository.findRentById(id).map(RentEntity::toDomain);
	}
    
}
