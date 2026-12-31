package br.com.morozini.spring_boot_essentials.model;

import java.util.List;

public record ListaChamados(String titulo, List<Chamado> chamados) {
}