package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.domain.medico.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("medicos")
@SecurityRequirement(name = "bearer-key")
public class MedicoController {

    @Autowired
    private MedicoRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrarMedicos(@RequestBody @Valid DadosCadastroMedicos dados, UriComponentsBuilder uriBuilder){
        System.out.println(dados);

        var medico = new Medico(dados);
        repository.save(medico);

        var uri = uriBuilder.path("/medicos/{id}").buildAndExpand(medico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DadosDetalheMedico(medico));
    }

    @GetMapping()
    public ResponseEntity<Page<DadosListagemMedicos>> listarMedicos(
            @PageableDefault(
                    size=10,
                    sort = {"nome"}
            )
            Pageable paginacao) {
        var page = repository.findAll(paginacao)
                .map( DadosListagemMedicos::new);

        return ResponseEntity.ok(page);
    }

    @GetMapping("/listarMedicosAtivos")
    public ResponseEntity<Page<DadosListagemMedicos>> listarMedicosAtivos(
            @PageableDefault(
                    size=10,
                    sort = {"nome"}
            )
            Pageable paginacao) {
        var page = repository.findAllByAtivoTrue(paginacao)
                .map( DadosListagemMedicos::new);

        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity atualizarMedico(@RequestBody @Valid DadosAtualizarMedicos dados){
        System.out.println(dados);

        var medico = repository.getReferenceById(dados.id());
        medico.atualizaInformacoesMedico(dados);

        return ResponseEntity.ok(new DadosDetalheMedico(medico));
    }

    @DeleteMapping("/excluir/{id}")
    @Transactional
    public ResponseEntity excluirMedico(@PathVariable Long id) {

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/inativarMedico/{id}")
    @Transactional
    public ResponseEntity inativaMedico(@PathVariable Long id){
        var medico = repository.getReferenceById(id);
        medico.inativaMedico(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity detalharMedico(@PathVariable Long id){
        var medico = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosDetalheMedico(medico));
    }
}
