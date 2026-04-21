package id.co.xl.task.subscribertransaction.model.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class TransactionDetail {
    private Long id;
    private String msisdn;
    private Long amount;
    private LocalDateTime transactionDate;
}