package professor.demo.model; 

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class PerfilProfessor {
    @Id
    private String professorId; 
    private String categoriaTitulacao;
    private String instituicaoTitulacao;
    private String cursoTitulacao;
    private Integer anoConclusao;
}