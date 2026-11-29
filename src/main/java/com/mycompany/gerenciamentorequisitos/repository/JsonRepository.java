package com.mycompany.gerenciamentorequisitos.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.mycompany.gerenciamentorequisitos.model.GenovaDatabase;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Persistência em arquivo JSON.
 *
 * Os dados são carregados uma única vez e mantidos em memória: todos os
 * serviços compartilham o mesmo objeto, então uma alteração feita em uma
 * tela aparece nas demais sem precisar reler o arquivo.
 * A gravação é segura: escreve em um arquivo temporário, guarda uma cópia
 * (.bak) da versão anterior e só então substitui o arquivo principal.
 */
public class JsonRepository implements GenovaRepository {

    public static final String CAMINHO_PADRAO = "dados/genova.json";

    private static JsonRepository instancia;

    private final Path arquivo;
    private final Gson gson;
    private GenovaDatabase cache;

    public JsonRepository() {
        this(CAMINHO_PADRAO);
    }

    public JsonRepository(String caminho) {
        this.arquivo = Paths.get(caminho);
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, new AdaptadorLocalDate())
                .registerTypeAdapter(LocalDateTime.class, new AdaptadorLocalDateTime())
                .create();
    }

    /** Repositório único usado por toda a aplicação. */
    public static synchronized JsonRepository getInstance() {
        if (instancia == null) {
            instancia = new JsonRepository();
        }
        return instancia;
    }

    @Override
    public synchronized GenovaDatabase carregar() {

        if (cache == null) {
            cache = lerDoDisco();
        }

        return cache;
    }

    @Override
    public synchronized void salvar(GenovaDatabase dados) {

        this.cache = dados;

        try {
            Path diretorio = arquivo.toAbsolutePath().getParent();
            Files.createDirectories(diretorio);

            Path temporario = diretorio.resolve(arquivo.getFileName() + ".tmp");

            try (Writer writer = Files.newBufferedWriter(
                    temporario, StandardCharsets.UTF_8)) {
                gson.toJson(dados, writer);
            }

            if (Files.exists(arquivo)) {
                Files.copy(arquivo, caminhoBackup(),
                        StandardCopyOption.REPLACE_EXISTING);
            }

            try {
                Files.move(temporario, arquivo,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporario, arquivo,
                        StandardCopyOption.REPLACE_EXISTING);
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Não foi possível salvar os dados do GenNOVA.", e);
        }
    }

    private GenovaDatabase lerDoDisco() {

        if (!Files.exists(arquivo)) {
            return NormalizadorDados.normalizar(new GenovaDatabase());
        }

        try {
            return NormalizadorDados.normalizar(ler(arquivo));

        } catch (IOException | RuntimeException principal) {

            // Arquivo principal ilegível: tenta a cópia de segurança
            Path backup = caminhoBackup();

            if (Files.exists(backup)) {
                try {
                    return NormalizadorDados.normalizar(ler(backup));
                } catch (IOException | RuntimeException ignorada) {
                    // cai na exceção abaixo
                }
            }

            throw new IllegalStateException(
                    "Não foi possível ler o arquivo de dados (" + arquivo
                    + "). Verifique se o JSON está íntegro.", principal);
        }
    }

    private GenovaDatabase ler(Path caminho) throws IOException {

        try (Reader reader = Files.newBufferedReader(
                caminho, StandardCharsets.UTF_8)) {

            GenovaDatabase dados = gson.fromJson(reader, GenovaDatabase.class);

            return dados != null ? dados : new GenovaDatabase();
        }
    }

    private Path caminhoBackup() {
        return arquivo.toAbsolutePath().getParent()
                .resolve(arquivo.getFileName() + ".bak");
    }

    // ------------------------------------------------------------------
    // Adaptadores de data (o Gson não serializa java.time por conta própria)
    // ------------------------------------------------------------------
    private static class AdaptadorLocalDate
            implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate> {

        @Override
        public JsonElement serialize(LocalDate data, Type tipo,
                JsonSerializationContext contexto) {
            return new JsonPrimitive(data.toString());
        }

        @Override
        public LocalDate deserialize(JsonElement json, Type tipo,
                JsonDeserializationContext contexto) throws JsonParseException {
            return LocalDate.parse(json.getAsString());
        }
    }

    private static class AdaptadorLocalDateTime
            implements JsonSerializer<LocalDateTime>, JsonDeserializer<LocalDateTime> {

        @Override
        public JsonElement serialize(LocalDateTime data, Type tipo,
                JsonSerializationContext contexto) {
            return new JsonPrimitive(data.toString());
        }

        @Override
        public LocalDateTime deserialize(JsonElement json, Type tipo,
                JsonDeserializationContext contexto) throws JsonParseException {
            return LocalDateTime.parse(json.getAsString());
        }
    }
}
