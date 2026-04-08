package com.fx.properties;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@Getter
@Setter
@Component
@PropertySource("classpath:application.properties")
public class TransferProperties {

    @Value("${account.default-amount}")
    public Integer defaultAmount;

    @Value("${account.transfer-commission}")
    public Integer defaultCommission;

}
