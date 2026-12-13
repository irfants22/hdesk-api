package personal.api.ticket.ticketdailysequence;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

public interface TicketDailySequenceRepository extends JpaRepository<TicketDailySequence, LocalDate> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT d FROM TicketDailySequence d WHERE d.seqDate = :date")
    Optional<TicketDailySequence> findByDateForUpdate(@Param("date") LocalDate date);

    @Modifying
    @Query(value = "INSERT INTO ticket_daily_sequences (seq_date, last_number) VALUES (:date, 0) ON CONFLICT (seq_date) DO NOTHING", nativeQuery = true)
    void createOrDoNothing(@Param("date") LocalDate date);
}
