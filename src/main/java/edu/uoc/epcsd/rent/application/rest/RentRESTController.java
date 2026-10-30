package edu.uoc.epcsd.rent.application.rest;

import edu.uoc.epcsd.rent.application.rest.request.RentRequest;
import edu.uoc.epcsd.rent.domain.Item;
import edu.uoc.epcsd.rent.domain.Rent;
import edu.uoc.epcsd.rent.domain.service.RentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.util.List;

@Log4j2
@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@RestController
@RequestMapping("/rents")
public class RentRESTController {

    private final RentService rentService;
    
    @PostMapping("/")
    public ResponseEntity<Long> createRent(@RequestBody @Valid RentRequest createRentRequest) {
        log.trace("createRent");

        try {
            log.trace("Creating Rent " + createRentRequest);
            Long rentId = rentService.createRent(Rent.builder()
                    .fromDate(createRentRequest.getFromDate())
                    .toDate(createRentRequest.getToDate())
                    .totalPrice(createRentRequest.getTotalPrice())
                    .emailUser(createRentRequest.getEmailUser())
                    .item(createRentRequest.getItem())
                    .build());  
            URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{rentId}")
                    .buildAndExpand(rentId)
                    .toUri();

            return ResponseEntity.created(uri).body(rentId);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e+"", e);
        }
    }

    @PutMapping("/{rentId}")
    public ResponseEntity<Boolean> updateRent(@PathVariable @NotNull Long rentId, @RequestBody @Valid RentRequest updateRentRequest) {
        log.trace("updateRent");
        log.info(rentId);
        try {
			log.trace("modify Rent Details " + updateRentRequest);
            rentService.updateRent(rentId, updateRentRequest.getFromDate(), updateRentRequest.getToDate(), updateRentRequest.getTotalPrice(), 
            		updateRentRequest.getEmailUser(), updateRentRequest.getItem());
                                
            return new ResponseEntity<>(true, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e+"", e);
        }

    }

    @PatchMapping("/{rentId}/cancel")
    public ResponseEntity<Boolean> cancelRent(@PathVariable @NotNull Long rentId) {
        log.trace("cancelRent");
        try {
        	log.trace("Cancel Rent number " + rentId);
        	rentService.cancelRent(rentId);
                                
            return new ResponseEntity<>(true, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e+"", e);
        }
    }
 
    @PatchMapping("/{rentId}/return")
    public ResponseEntity<Boolean> processReturnRent(@PathVariable @NotNull Long rentId) {
        log.trace("processReturnRent");
        try {
			log.trace("Return Rent number " +rentId);
            rentService.processReturnRent(rentId);
                                
            return new ResponseEntity<>(true, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e+"", e);
        }
    }
        
    @GetMapping("/{rentId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<Rent> findByRentId(@PathVariable @NotNull Long rentId) {
        log.trace("getRent");

        return rentService.findRentById(rentId).map(session -> ResponseEntity.ok().body(session))
                .orElseThrow(() -> new IllegalArgumentException("The "+rentId+"th rent does not exist!"));
    }

    
    @GetMapping("/user/{email}")
    @ResponseStatus(HttpStatus.OK)
    public List<Rent> findRentsByUser(@PathVariable @NotNull String email) {
        log.trace("findRentsByUser");
        return rentService.findRentsByUser(email);
    }
    
	@GetMapping("/")
    @ResponseStatus(HttpStatus.OK)
    public List<Rent> findAllRents() {
        log.trace("findCourses");

        return rentService.findAllRents();
    }
    
	@GetMapping("/available")
    @ResponseStatus(HttpStatus.OK)
    public List<Item> findRentAvailableItems() {
        log.trace("findRentAvailableItems");
        return rentService.findRentAvailableItems();
    }






}
