package com.Suporte.Suporte.Controllers;

import com.Suporte.Suporte.Models.ChamadoModel;
import com.Suporte.Suporte.Repositories.ChamadoRepository;
import com.Suporte.Suporte.Services.ChamadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    @Autowired
    private ChamadoService chamadoService;


    @PostMapping
    public ResponseEntity<ChamadoModel> criarChamado(@RequestBody ChamadoModel chamadoModel){
        ChamadoModel request = chamadoService.criarChamado(chamadoModel);

        URI uri = URI.create("/chamados/" + request.getId());

        return ResponseEntity.created(uri).body(request);
    }


    @GetMapping
    public ResponseEntity<List<ChamadoModel>> findAll(){

        List<ChamadoModel> request = chamadoService.findAll();
        return ResponseEntity.ok().body(request);
    }


    @GetMapping("/{id}")
    public ResponseEntity<ChamadoModel> buscarChamadoPorId(@PathVariable Integer id){
        ChamadoModel chamado = chamadoService.buscarChamadoPorId(id);

        return ResponseEntity.ok().body(chamado);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarChamado(@PathVariable Integer id){
        chamadoService.deletarChamado(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<ChamadoModel> atualizarChamadoPorId(@PathVariable Integer id, @RequestBody ChamadoModel chamadoModel){
        ChamadoModel chamado = chamadoService.atualizarChamadoPorId(id, chamadoModel);
        return ResponseEntity.ok().body(chamado);
    }










}
