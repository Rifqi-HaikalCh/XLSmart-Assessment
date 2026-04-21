package id.co.xl.task.subscribertransaction.usecase;

import id.co.xl.task.subscribertransaction.model.request.GetMonthlyTransactionRq;
import id.co.xl.task.subscribertransaction.model.response.GenericResponse;
import id.co.xl.task.subscribertransaction.model.response.GetPinRs;
import id.co.xl.task.subscribertransaction.model.response.MonthlyTransactionItemRs;
import id.co.xl.task.subscribertransaction.repository.TransactionRepository;
import id.co.xl.task.subscribertransaction.service.PinService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionUsecase {

    private final PinService pinService;
    private final TransactionRepository transactionRepository;

    public GenericResponse<List<MonthlyTransactionItemRs>> getMonthlyTransaction(GetMonthlyTransactionRq request) {
        GenericResponse<List<MonthlyTransactionItemRs>> response = new GenericResponse<>();

        GetPinRs mockResponse = pinService.getSubscriberPin(request.getMsisdn());

        if (mockResponse == null || "01".equals(mockResponse.getCode())) {
            return response.setStatus("failed")
                    .setCode("01")
                    .setMessage("subscriber not found")
                    .setData(null);
        }

        if (!request.getPin().equals(mockResponse.getData())) {
            return response.setStatus("failed")
                    .setCode("02")
                    .setMessage("invalid pin")
                    .setData(null);
        }

        List<MonthlyTransactionItemRs> transactionData = transactionRepository.getMonthlySummaryByMsisdn(request.getMsisdn());

        return response.setStatus("ok")
                .setCode("00")
                .setMessage("success")
                .setData(transactionData);
    }
}