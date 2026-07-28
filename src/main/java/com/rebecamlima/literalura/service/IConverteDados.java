package com.rebecamlima.literalura.service;

public interface IConverteDados {
    <T> T obterDados(String json, Class<T> classe);
}