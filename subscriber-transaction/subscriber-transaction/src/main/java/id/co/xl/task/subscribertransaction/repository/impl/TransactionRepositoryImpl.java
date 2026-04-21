package id.co.xl.task.subscribertransaction.repository.impl;

import id.co.xl.task.subscribertransaction.model.response.MonthlyTransactionItemRs;
import id.co.xl.task.subscribertransaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class TransactionRepositoryImpl implements TransactionRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<MonthlyTransactionItemRs> getMonthlySummaryByMsisdn(String msisdn) {
        String sql = "SELECT DATE_FORMAT(transaction_date, '%Y-%m') AS month, " +
                "SUM(amount) AS totalAmount, " +
                "COUNT(id) AS totalTransaction " +
                "FROM transaction " +
                "WHERE msisdn = ? " +
                "GROUP BY DATE_FORMAT(transaction_date, '%Y-%m') " +
                "ORDER BY month DESC";

        return jdbcTemplate.query(sql, (rs, rowNum) -> new MonthlyTransactionItemRs()
                        .setMonth(rs.getString("month"))
                        .setTotalAmount(rs.getLong("totalAmount"))
                        .setTotalTransaction(rs.getInt("totalTransaction")),
                msisdn);
    }
}