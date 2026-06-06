package professor.demo.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import professor.demo.model.Monitor;
import professor.demo.repository.MonitorRepository;

@Service
@RequiredArgsConstructor
public class MonitorService {

    private final MonitorRepository monitorRepository;

    public Monitor cadastrarMonitor(Monitor monitor, String professorId) {
        boolean jaExiste = monitorRepository.existsByMatriculaAlunoAndSemestreAndStatusNot(
                monitor.getMatriculaAluno(), 
                monitor.getSemestre(), 
                "CANCELADO"
        );

        if (jaExiste) {
            throw new RuntimeException("O aluno já atua como monitor em outra disciplina neste semestre.");
        }

        monitor.setProfessorId(professorId);
        monitor.setStatus("ATIVO");
        return monitorRepository.save(monitor);
    }
}