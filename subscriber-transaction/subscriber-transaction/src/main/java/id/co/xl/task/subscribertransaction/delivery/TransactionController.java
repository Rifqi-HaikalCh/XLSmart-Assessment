package id.co.xl.task.subscribertransaction.delivery;

import id.co.xl.task.subscribertransaction.model.request.GetMonthlyTransactionRq;
import id.co.xl.task.subscribertransaction.model.response.GenericResponse;
import id.co.xl.task.subscribertransaction.model.response.MonthlyTransactionItemRs;
import id.co.xl.task.subscribertransaction.usecase.TransactionUsecase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionUsecase transactionUsecase;

    @PostMapping("/monthly")
    public ResponseEntity<GenericResponse<List<MonthlyTransactionItemRs>>> getMonthlyTransaction(
            @RequestBody GetMonthlyTransactionRq request) {

        GenericResponse<List<MonthlyTransactionItemRs>> response = transactionUsecase.getMonthlyTransaction(request);

        if ("00".equals(response.getCode())) {
            return ResponseEntity.ok(response);
        } else if ("01".equals(response.getCode())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
}