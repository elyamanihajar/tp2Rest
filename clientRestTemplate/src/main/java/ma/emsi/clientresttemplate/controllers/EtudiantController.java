package ma.emsi.clientresttemplate.controllers;

import ma.emsi.clientresttemplate.services.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class EtudiantController {
    @Autowired
    EtudiantService etudiantService;

    @GetMapping("/students")
    public List<Map<String, Object>> getEtudiants() {
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{p}")
    public Map<String, Object> getEtudiantById(@PathVariable("p") Integer id) {
        return etudiantService.getEtudiantById(id);
    }
    @PostMapping
    public void addEtudiant(@RequestBody Map<String, Object> etudiant) {
        etudiantService.addEtudiant(etudiant);
    }
    @PutMapping("/{p}")
    public String updateEtudiant(@PathVariable("p") Integer id,@RequestBody Map<String, Object> etudiant) {
        return etudiantService.updateEtudiant(id,etudiant);
    }
    @DeleteMapping("/{p}")
    public String deleteEtudiant(@PathVariable("p") Integer id) {
        return etudiantService.deleteEtudiant(id);
    }
    @GetMapping("/nom/{n}")
    public List<Map<String, Object>> getEtudiantsParNom(@PathVariable("n") String nom) {
        return etudiantService.getEtudiantsByName(nom);
    }
    @GetMapping("/{p}/{s}/{t}") //http://localhost:8081/etudiants/0/2/nom,desc
    public List<Map<String, Object>> getEtudiants(@PathVariable("p") int page,@PathVariable("s") int size, @PathVariable("t") String sort){
        return etudiantService.getEtudiants(page, size, sort);
    }
}
