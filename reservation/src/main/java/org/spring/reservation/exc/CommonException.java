package org.spring.reservation.exc;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.spring.reservation.dto.ErrorDetailDto;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
public class CommonException extends RuntimeException {

    private ErrorDetailDto detailDto;
}
