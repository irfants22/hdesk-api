package personal.api.ticket;

import personal.api.category.CategoryMapper;
import personal.api.priority.PriorityMapper;
import personal.api.status.StatusMapper;
import personal.api.ticket.dto.TicketDto;
import personal.api.user.UserMapper;

public class TicketMapper {

    public static TicketDto toTicketResponse(Ticket ticket) {
        return TicketDto.builder()
                .id(ticket.getId())
                .ticketNumber(ticket.getTicketNumber())
                .subject(ticket.getSubject())
                .description(ticket.getDescription())
                .requester(UserMapper.toUserResponse(ticket.getRequester()))
                .category(CategoryMapper.toCategoryResponse(ticket.getCategory()))
                .priority(PriorityMapper.toPriorityResponse(ticket.getPriority()))
                .status(StatusMapper.toStatusResponse(ticket.getStatus()))
                .build();
    }
}
