package professor.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import professor.demo.model.RelatorioMonitoria;
import java.util.UUID;

public interface RelatorioMonitoriaRepository extends JpaRepository<RelatorioMonitoria, UUID> {
}