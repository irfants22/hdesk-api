package personal.api.ticket;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import personal.api.common.response.ApiResponse;
import personal.api.ticket.dto.CreateTicketRequestDto;
import personal.api.ticket.dto.TicketDto;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping()
    public ApiResponse<TicketDto> createTicket(
            @AuthenticationPrincipal String email,
            @RequestBody CreateTicketRequestDto request) {
        TicketDto result = ticketService.createTicket(email, request);
        return ApiResponse.ok(result);
    }

}
