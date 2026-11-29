package com.mycompany.gerenciamentorequisitos.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDate;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author xnd
 */
public class JsonRepository {

    private final String CAMINHO_ARQUIVO = "dados/genova.json";
    private final Gson gson;

    public JsonRepository() {
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(
                        LocalDate.class,
                        (com.google.gson.JsonSerializer<LocalDate>)
                        (data, tipo, contexto) -> data == null
                                ? null
                                : new com.google.gson.JsonPrimitive(data.toString())
                )
                .registerTypeAdapter(
                        LocalDate.class,
                        (com.google.gson.JsonDeserializer<LocalDate>)
                        (json, tipo, contexto) -> json == null || json.isJsonNull()
                                ? null
                                : LocalDate.parse(json.getAsString())
                )
                .create();
    }

    public GenovaDatabase carregar() {
        File arquivo = new File(CAMINHO_ARQUIVO);

        if (!arquivo.exists()) {
            return new GenovaDatabase();
        }

        try (FileReader reader = new FileReader(arquivo)) {
            GenovaDatabase dados = gson.fromJson(reader, GenovaDatabase.class);

            return dados != null ? dados : new GenovaDatabase();

        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar os dados do GenNOVA.", e);
        }
    }

    public void salvar(GenovaDatabase dados) {
        File arquivo = new File(CAMINHO_ARQUIVO);

        File diretorio = arquivo.getParentFile();

        if (!diretorio.exists()) {
            diretorio.mkdirs();
        }

        try (FileWriter writer = new FileWriter(arquivo)) {
            gson.toJson(dados, writer);

        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar os dados do GenNOVA.", e);
        }
    }
}
