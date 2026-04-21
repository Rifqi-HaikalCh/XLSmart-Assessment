package id.co.xl.task.subscribertransaction.usecase;

import id.co.xl.task.subscribertransaction.model.request.GetMonthlyTransactionRq;
import id.co.xl.task.subscribertransaction.model.response.GenericResponse;
import id.co.xl.task.subscribertransaction.model.response.GetPinRs;
import id.co.xl.task.subscribertransaction.model.response.MonthlyTransactionItemRs;
import id.co.xl.task.subscribertransaction.repository.TransactionRepository;
import id.co.xl.task.subscribertransaction.service.PinService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class TransactionUsecaseTest {

    @Mock
    private PinService pinService;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private TransactionUsecase transactionUsecase;

    @Test
    void getMonthlyTransaction_Success() {
        GetMonthlyTransactionRq request = new GetMonthlyTransactionRq()
                .setMsisdn("62819123456")
                .setPin("1234");

        GetPinRs mockPin = new GetPinRs().setCode("00").setData("1234");
        Mockito.when(pinService.getSubscriberPin("62819123456")).thenReturn(mockPin);

        MonthlyTransactionItemRs mockData = new MonthlyTransactionItemRs()
                .setMonth("2024-04")
                .setTotalAmount(100000L)
                .setTotalTransaction(10);
        Mockito.when(transactionRepository.getMonthlySummaryByMsisdn("62819123456"))
                .thenReturn(Collections.singletonList(mockData));

        GenericResponse<List<MonthlyTransactionItemRs>> response = transactionUsecase.getMonthlyTransaction(request);

        Assertions.assertEquals("ok", response.getStatus());
        Assertions.assertEquals("00", response.getCode());
        Assertions.assertNotNull(response.getData());
        Assertions.assertEquals(1, response.getData().size());
    }

    @Test
    void getMonthlyTransaction_Failed_InvalidPin() {
        GetMonthlyTransactionRq request = new GetMonthlyTransactionRq()
                .setMsisdn("62819123456")
                .setPin("9999");

        GetPinRs mockPin = new GetPinRs().setCode("00").setData("1234");
        Mockito.when(pinService.getSubscriberPin("62819123456")).thenReturn(mockPin);

        GenericResponse<List<MonthlyTransactionItemRs>> response = transactionUsecase.getMonthlyTransaction(request);

        Assertions.assertEquals("failed", response.getStatus());
        Assertions.assertEquals("02", response.getCode());
    }

    @Test
    void getMonthlyTransaction_Failed_SubscriberNotFound() {
        GetMonthlyTransactionRq request = new GetMonthlyTransactionRq()
                .setMsisdn("628191")
                .setPin("1234");

        GetPinRs mockPin = new GetPinRs().setCode("01");
        Mockito.when(pinService.getSubscriberPin("628191")).thenReturn(mockPin);

        GenericResponse<List<MonthlyTransactionItemRs>> response = transactionUsecase.getMonthlyTransaction(request);

        Assertions.assertEquals("failed", response.getStatus());
        Assertions.assertEquals("01", response.getCode());
    }
}