package personal.api.ticket.ticketdailysequence;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketDailySequenceService {

    private static final ZoneId BUSINESS_ZONE = ZoneId.of("Asia/Jakarta");
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("ddMMyy");

    private final TicketDailySequenceRepository ticketDailySequenceRepository;

    @Transactional
    public String generateTicketNumber() {
        LocalDate today = LocalDate.now(BUSINESS_ZONE);

        ticketDailySequenceRepository.createOrDoNothing(today);

        TicketDailySequence existingSequence = ticketDailySequenceRepository.findByDateForUpdate(today).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket sequence row is missing"));

        Long lastNumber = existingSequence.getLastNumber() + 1;
        existingSequence.setLastNumber(lastNumber);

        return "TCK-%s-%06d".formatted(today.format(DATE_FORMAT), lastNumber);
    }
}
