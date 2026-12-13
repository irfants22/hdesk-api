package personal.api.ticket.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTicketRequestDto {

    private String subject;

    private String description;

    private UUID categoryId;

    private UUID priorityId;
}
