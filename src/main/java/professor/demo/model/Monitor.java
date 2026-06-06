package professor.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Entity
public class Monitor {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String matriculaAluno;
    private String nomeCompleto;
    private String disciplina;
    private String professorId; 
    private String semestre;
    private String tipoMonitoria; 
    private String localAtuacao;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private LocalDate dataCadastro = LocalDate.now();
    private String status; 
}