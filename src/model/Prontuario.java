package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Só existe dentro de um Animal (composição). Construtor sem modificador: só o pacote model cria. */
public class Prontuario {
    private final List<String> registros = new ArrayList<>();

    Prontuario() { }

    public void adicionarRegistro(String registro) { registros.add(registro); }

    public List<String> getRegistros() { return Collections.unmodifiableList(registros); }
}
