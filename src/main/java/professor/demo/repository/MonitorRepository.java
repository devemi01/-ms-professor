package professor.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import professor.demo.model.Monitor;
import java.util.List;
import java.util.UUID;

public interface MonitorRepository extends JpaRepository<Monitor, UUID> {
    boolean existsByMatriculaAlunoAndSemestreAndStatusNot(String matriculaAluno, String semestre, String status);
    List<Monitor> findByProfessorIdAndStatus(String professorId, String status);
    List<Monitor> findByProfessorId(String professorId);
}