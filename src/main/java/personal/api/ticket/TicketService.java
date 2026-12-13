package personal.api.ticket;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import personal.api.category.Category;
import personal.api.category.CategoryRepository;
import personal.api.priority.Priority;
import personal.api.priority.PriorityRepository;
import personal.api.status.Status;
import personal.api.status.StatusRepository;
import personal.api.ticket.dto.CreateTicketRequestDto;
import personal.api.ticket.dto.TicketDto;
import personal.api.ticket.ticketdailysequence.TicketDailySequenceService;
import personal.api.user.User;
import personal.api.user.UserRepository;

@Service
@RequiredArgsConstructor
public class TicketService {

        private final TicketRepository ticketRepository;
        private final UserRepository userRepository;
        private final CategoryRepository categoryRepository;
        private final PriorityRepository priorityRepository;
        private final StatusRepository statusRepository;

        private final TicketDailySequenceService ticketDailySequenceService;

        @Transactional
        public TicketDto createTicket(String email, CreateTicketRequestDto request) {
                User requester = userRepository.findByEmail(email).orElseThrow(
                                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

                Category category = categoryRepository.findById(request.getCategoryId()).orElseThrow(
                                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found"));

                if (!category.isActive()) {
                        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category is not active");
                }

                Priority priority = priorityRepository.findById(request.getPriorityId()).orElseThrow(
                                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Priority not found"));

                Status status = statusRepository.findByName("OPEN").orElseThrow(
                                () -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                                                "The 'Open' status was not found or has not been created"));

                String ticketNumber = ticketDailySequenceService.generateTicketNumber();

                Ticket ticket = new Ticket();
                ticket.setTicketNumber(ticketNumber);
                ticket.setSubject(request.getSubject());
                ticket.setDescription(request.getDescription());
                ticket.setRequester(requester);
                ticket.setCategory(category);
                ticket.setPriority(priority);
                ticket.setStatus(status);
                ticketRepository.save(ticket);

                return TicketMapper.toTicketResponse(ticket);
        }
}
