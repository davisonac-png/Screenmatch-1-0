package br.com.alura.Screenmatch10.service;

public interface iConverteDados {
   <T> T obterDados(String json, Class<T> classe);
}
