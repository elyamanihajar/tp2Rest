package ma.emsi.clientresttemplate.services;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class EtudiantService {
    private final RestTemplate restTemplate=new RestTemplate();
    String url1="http://localhost:8080/tp2/rest/students";
    private static final String url2 = "http://localhost:8080/tp2/rest/students/search/findEtudiantByNom?nom={nom}";

    public List<Map<String,Object>> getAllEtudiants(){
        Map response=restTemplate.getForObject(url1,Map.class);
        //List<Map<String,Object>> list=restTemplate.getForObject(url1,List.class).get("_embedded");
        return (List<Map<String,Object>>)((Map)response.get("_embedded")).get("etudiants");
    }

    public List<Map<String, Object>> getEtudiantsByName(String nom) {
        Map response = restTemplate.getForObject(url2, Map.class,nom);
        return (List<Map<String, Object>>) ((Map)response.get("_embedded")).get("etudiants");
    }

    public Map<String, Object> getEtudiantById(Integer id) {
        return restTemplate.getForObject(url1 + "/" + id, Map.class);
    }
    
    public void addEtudiant(Map<String, Object> etudiant) {
        restTemplate.postForObject(url1, etudiant, Map.class);
    }
    
    public String deleteEtudiant(Integer id) {
        String url = url1 + "/" + id;
        restTemplate.delete(url);
        return "Etudiant " + id + " deleted";
    }
    
    public String updateEtudiant(Integer id, Map<String, Object> etudiant) {
        String url = url1 + "/" + id;
        restTemplate.put(url, etudiant);
        return "Etudiant " + id + " updated";
    }
    public List<Map<String, Object>> getEtudiants(int page, int size, String sort) {
        String url = url1 + "?page={page}&size={size}&sort={sort}";
        Map response = restTemplate.getForObject(url, Map.class,page,size,sort);
        return (List<Map<String, Object>>) ((Map)response.get("_embedded")).get("etudiants");
    }
}
