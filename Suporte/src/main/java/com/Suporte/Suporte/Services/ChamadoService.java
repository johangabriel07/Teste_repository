package com.Suporte.Suporte.Services;


import com.Suporte.Suporte.Models.ChamadoModel;
import com.Suporte.Suporte.Repositories.ChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {

    @Autowired
    private ChamadoRepository chamadoRepository;


    public ChamadoModel criarChamado(ChamadoModel chamadoModel){
        return chamadoRepository.save(chamadoModel);
    }


    public List<ChamadoModel> findAll(){
        return chamadoRepository.findAll();
    }


    public ChamadoModel buscarChamadoPorId(Integer id){
        return chamadoRepository.findById(id).get();
    }


    public void deletarChamado(Integer id){
        chamadoRepository.deleteById(id);
    }



    public ChamadoModel atualizarChamadoPorId(Integer id, ChamadoModel chamadoModel){
        ChamadoModel chamado = chamadoRepository.findById(id).get();
        chamado.setDescricao(chamadoModel.getDescricao());
        chamado.setTitulo(chamadoModel.getTitulo());
        chamado.setStatus(chamadoModel.getStatus());
        return chamadoRepository.save(chamado);
    }



}

