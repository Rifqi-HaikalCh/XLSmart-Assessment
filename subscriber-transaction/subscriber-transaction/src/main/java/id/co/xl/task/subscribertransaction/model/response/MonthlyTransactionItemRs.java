package id.co.xl.task.subscribertransaction.model.response;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class MonthlyTransactionItemRs {
    private String month;
    private Long totalAmount;
    private Integer totalTransaction;
}