package com.fatihsengun.dto;

import com.fatihsengun.entity.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = false)
@NoArgsConstructor
@AllArgsConstructor
public class DtoWallet extends BaseEntity {
    private BigDecimal balance;

    private String currency;
}
