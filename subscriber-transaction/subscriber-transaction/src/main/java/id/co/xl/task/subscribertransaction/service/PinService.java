package id.co.xl.task.subscribertransaction.service;

import id.co.xl.task.subscribertransaction.model.response.GetPinRs;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class PinService {

    private final RestTemplate restTemplate;

    public GetPinRs getSubscriberPin(String msisdn) {
        String url = "https://4k38m.wiremockapi.cloud/subscriber/" + msisdn + "/pin";

        try {
            return restTemplate.getForObject(url, GetPinRs.class);
        } catch (HttpClientErrorException.NotFound e) {
            return new GetPinRs()
                    .setStatus("failed")
                    .setCode("01")
                    .setMessage("subscriber not found");
        } catch (Exception e) {
            return new GetPinRs()
                    .setStatus("failed")
                    .setCode("99")
                    .setMessage("system error");
        }
    }
}