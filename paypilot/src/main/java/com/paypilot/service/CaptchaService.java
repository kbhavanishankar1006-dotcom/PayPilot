package com.paypilot.service;
 
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.paypilot.entity.RecaptchaResponse;
 
import java.net.URI;
 
@Service
public class CaptchaService {
 
    @Value("${google.recaptcha.secret}")
    private String secret;
 
    @Value("${google.recaptcha.verify.url}")
    private String url;
 
    public boolean verifyCaptcha(String token) {
 
        try {
 
            RestTemplate restTemplate = new RestTemplate();
 
            URI uri = new URI(url + "?secret=" + secret + "&response=" + token);
 
            RecaptchaResponse response =
                    restTemplate.postForObject(uri, null, RecaptchaResponse.class);
 
            return response != null && response.isSuccess();
 
        } catch (Exception e) {
            return false;
        }
    }
}
 