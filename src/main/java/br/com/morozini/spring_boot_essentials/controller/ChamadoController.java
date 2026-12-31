package br.com.morozini.spring_boot_essentials.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.morozini.spring_boot_essentials.model.Chamado;
import br.com.morozini.spring_boot_essentials.model.ListaChamados;

@RestController
public class ChamadoController {

    @GetMapping("/chamados")
    public ListaChamados listar() {
         return new ListaChamados(
            "Lista de chamados",
        List.of(
            new Chamado(1L, "Impressora não imprime", "ABERTO"),
            new Chamado(2L, "Computador não liga", "EM ANDAMENTO")
            )      
        );
    }
}