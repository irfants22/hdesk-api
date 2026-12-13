package personal.api.ticket.ticketdailysequence;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ticket_daily_sequences")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketDailySequence {

    @Id
    @Column(name = "seq_date", nullable = false)
    private LocalDate seqDate;

    @Column(name = "last_number", nullable = false)
    private Long lastNumber;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
