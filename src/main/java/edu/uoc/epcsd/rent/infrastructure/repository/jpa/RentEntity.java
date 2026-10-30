package edu.uoc.epcsd.rent.infrastructure.repository.jpa;

import edu.uoc.epcsd.rent.domain.RentStatus;
import edu.uoc.epcsd.rent.domain.Rent;
import lombok.*;

import java.util.Date;
import jakarta.persistence.*;

@Entity(name = "rent")
@ToString
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class RentEntity implements DomainTranslatable<Rent> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fromdate", nullable = false)
    private Date fromDate;
    
    @Column(name = "todate", nullable = false)
    private Date toDate;

    @Column(name = "totalprice", nullable = false)
    private Long totalPrice;
    
    @Column(name = "emailuser", nullable = false)
    private String emailUser;
    
    @Column(name = "item", nullable = false)
    private String item;
    
    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private RentStatus status = RentStatus.PLANNED;  

    public static RentEntity fromDomain(Rent rent) {
        if (rent == null) {
            return null;
        }

        return RentEntity.builder()
                .id(rent.getId())
                .fromDate(rent.getFromDate())
                .toDate(rent.getToDate())
                .totalPrice(rent.getTotalPrice())
                .emailUser(rent.getEmailUser())
                .item(rent.getItem())
                .status(rent.getStatus())
                .build();
    }
    
	@Override
    public Rent toDomain() {
        return Rent.builder()
                .id(this.getId())
                .fromDate(this.getFromDate())
                .toDate(this.getToDate())
                .totalPrice(this.getTotalPrice())
                .emailUser(this.getEmailUser())
                .item(this.getItem())
                .status(this.getStatus())
                .build();
    }

}
