package com.microservices.userservices.commonresponse;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommonResponse {
    private String message;
    private Boolean isError;
    private Object data;
}
