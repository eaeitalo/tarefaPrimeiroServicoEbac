package br.com.italohenri.animals_service.repositorios;

import br.com.italohenri.animals_service.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal,Integer> {
    @Query("SELECT a FROM Animal a WHERE a.dataAdocao IS NULL ORDER BY a.dataEntrada")
    List<Animal> findNotAdopted();

    @Query("SELECT a FROM Animal a WHERE a.dataAdocao IS NOT NULL")
    List<Animal> findAdopted();

    @Query("SELECT a FROM Animal a WHERE a.especie = :especie")
    List<Animal> findByEspecie(String especie);

    @Query("SELECT a.nomeResebedor, COUNT(a) FROM Animal a " +
            "WHERE a.dataEntrada BETWEEN :dataInicio AND :dataFim " +
            "GROUP BY a.nomeResebedor")
    List<Object[]> countAnimaisPorFuncionarioPorPeriodo(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}
