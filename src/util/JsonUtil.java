package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

/** Usa a biblioteca externa Gson para exportar os dados da clínica em JSON. */
public class JsonUtil {
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDateTime.class,
                    (JsonSerializer<LocalDateTime>) (src, tipo, ctx) -> new JsonPrimitive(src.toString()))
            .create();

    private JsonUtil() { }

    public static String paraJson(Object objeto) { return GSON.toJson(objeto); }

    public static void exportar(Object objeto, String caminho) throws IOException {
        Files.writeString(Path.of(caminho), paraJson(objeto), StandardCharsets.UTF_8);
    }
}
