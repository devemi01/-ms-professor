package professor.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
public class RelatorioMonitoria {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @ManyToOne
    @JoinColumn(name = "monitor_id")
    private Monitor monitor;
    
    private String semestre;
    private Integer numeroAlunosAtendidos;
    private String ocorrencias;
    private String parecerFinal;
    private LocalDate dataLancamento = LocalDate.now();
}