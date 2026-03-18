package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.domain.paciente.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("pacientes")
@SecurityRequirement(name = "bearer-key")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrarPaciente(@RequestBody @Valid DadosCadastroPaciente dados, UriComponentsBuilder uriBuilder){
        System.out.println(dados);

        var paciente = repository.save(new Paciente(dados));
        var uri = uriBuilder.path("/pacientes/{id}").buildAndExpand(paciente.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalhePaciente(paciente));
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemPacientes>> listarPacientes(
            @PageableDefault(
                    size = 10,
                    sort = {"nome"}
            )
            Pageable paginacao){
        var page = repository.findAll(paginacao)
                .map(DadosListagemPacientes::new);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/listarPacientesAtivos")
    public ResponseEntity<Page<DadosListagemPacientes>> listarPacientesAtivos(
            @PageableDefault(
                    size = 10,
                    sort = {"nome"}
            )
            Pageable paginacao){
        var page = repository.findAllByAtivoTrue(paginacao)
                .map(DadosListagemPacientes::new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizarPaciente(@RequestBody @Valid DadosAtualizarPaciente dados){
        System.out.println(dados);
        var paciente = repository.getReferenceById(dados.id());
        paciente.atualizaInformacoesPaciente(dados);
        return ResponseEntity.ok(new DadosDetalhePaciente(paciente));
    }

    @DeleteMapping("/excluir/{id}")
    @Transactional
    public ResponseEntity excluirPaciente(@PathVariable Long id){

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/inativarPaciente/{id}")
    @Transactional
    public ResponseEntity inativarPaciente(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        paciente.inativarPaciente();
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity detalharPaciente(@PathVariable Long id){
        var paciente = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalhePaciente(paciente));
    }
}
