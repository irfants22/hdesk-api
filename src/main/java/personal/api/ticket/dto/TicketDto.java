package personal.api.ticket.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import personal.api.category.dto.CategoryDto;
import personal.api.priority.dto.PriorityDto;
import personal.api.status.dto.StatusDto;
import personal.api.user.dto.UserDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketDto {

    private UUID id;

    private String ticketNumber;

    private String subject;

    private String description;

    private UserDto requester;

    private CategoryDto category;

    private PriorityDto priority;

    private StatusDto status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private LocalDateTime resolvedAt;

    private LocalDateTime closedAt;

    private LocalDateTime deletedAt;
}
