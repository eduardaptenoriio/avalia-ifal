package com.mycompany.avaliaifal;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Lê o arquivo config.properties, que fica fora do GitHub. */
public final class Configuracao {

    private static final Properties VALORES = carregar();

    private Configuracao() {
    }

    public static String get(String chave) {
        return VALORES.getProperty(chave, "");
    }

    private static Properties carregar() {
        Properties p = new Properties();
        try (Reader r = Files.newBufferedReader(Path.of("config.properties"), StandardCharsets.UTF_8)) {
            p.load(r);
        } catch (IOException e) {
            System.err.println("Crie o arquivo config.properties a partir de config.exemplo.properties.");
        }
        return p;
    }
}
