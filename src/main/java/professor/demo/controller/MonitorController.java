package professor.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

import professor.demo.model.Monitor;
import professor.demo.repository.MonitorRepository;
import professor.demo.service.MonitorService;

import java.util.List;

@RestController
@RequestMapping("/api/monitores")
@RequiredArgsConstructor
public class MonitorController {

    private final MonitorService monitorService;
    private final MonitorRepository monitorRepository;

    @PostMapping
    public ResponseEntity<Monitor> cadastrar(
            @RequestBody Monitor monitor,
            @RequestHeader("X-Professor-Id") String professorId) { 
        
        Monitor novoMonitor = monitorService.cadastrarMonitor(monitor, professorId);
        return ResponseEntity.status(201).body(novoMonitor);
    }

    @GetMapping("/ativos")
    public ResponseEntity<List<Monitor>> listarAtivos(
            @RequestHeader("X-Professor-Id") String professorId) {
        
        return ResponseEntity.ok(monitorRepository.findByProfessorIdAndStatus(professorId, "ATIVO"));
    }

    @GetMapping("/historico")
    public ResponseEntity<List<Monitor>> listarHistorico(
            @RequestHeader("X-Professor-Id") String professorId) {
        
        return ResponseEntity.ok(monitorRepository.findByProfessorId(professorId));
    }
}
