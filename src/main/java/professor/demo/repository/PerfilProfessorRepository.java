package professor.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import professor.demo.model.PerfilProfessor;

public interface PerfilProfessorRepository extends JpaRepository<PerfilProfessor, String> {
}