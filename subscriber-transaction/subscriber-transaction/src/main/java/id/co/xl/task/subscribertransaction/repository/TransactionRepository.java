package id.co.xl.task.subscribertransaction.repository;

import id.co.xl.task.subscribertransaction.model.response.MonthlyTransactionItemRs;
import java.util.List;

public interface TransactionRepository {
    List<MonthlyTransactionItemRs> getMonthlySummaryByMsisdn(String msisdn);
}