package ma.emsi.feignclient.dao;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@FeignClient(name = "etudiant-service", url = "http://localhost:8080/tp2/rest")
public interface EtudiantClient {
    @GetMapping(value="/students", produces = "application/json")
    Map<String, Object> getAllEtudiants();
}
