package br.com.italohenri.animals_service.controllers;

import br.com.italohenri.animals_service.entidades.Animal;
import br.com.italohenri.animals_service.entidades.RelatorioFuncionarioDTO;
import br.com.italohenri.animals_service.repositorios.AnimalRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/animais")
public class AnimalController {
    private AnimalRepository repository;

    public AnimalController(AnimalRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    private List<Animal> findAll() {
        return repository.findAll();
    }

    @PostMapping
    private Animal create(@RequestBody Animal animal) {
        return repository.save(animal);
    }

    @GetMapping("/not-adopted")
    private List<Animal> findNotAdopted() {
        return repository.findNotAdopted();
    }

    @GetMapping("/adopted")
    private List<Animal> findAdopted() {
        return repository.findAdopted();
    }

    @GetMapping("/especie/{especie}")
    public List<Animal> findByEspecie(@PathVariable String especie) {
        return repository.findByEspecie(especie);
    }

    @GetMapping("/relatorio/funcionarios")
    public List<RelatorioFuncionarioDTO> getRelatorioFuncionarios(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {

        if (dataInicio.until(dataFim).getYears() >= 1) {
            throw new IllegalArgumentException("O intervalo máximo é de 1 ano");
        }

        List<Object[]> resultados = repository.countAnimaisPorFuncionarioPorPeriodo(dataInicio, dataFim);

        return resultados.stream()
                .map(result -> new RelatorioFuncionarioDTO(
                        (String) result[0],
                        (Long) result[1]
                ))
                .collect(Collectors.toList());
    }
}
