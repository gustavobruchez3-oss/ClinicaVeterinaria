package patterns.strategy;

import model.Tutor;

/** 15% de desconto para tutores com 2 ou mais animais cadastrados. */
public class DescontoTutorFiel implements DescontoStrategy {
    private final Tutor tutor;

    public DescontoTutorFiel(Tutor tutor) { this.tutor = tutor; }

    @Override
    public double aplicar(double valor) {
        return tutor.getAnimais().size() >= 2 ? valor * 0.85 : valor;
    }

    @Override
    public String getNome() { return "tutor fiel -15% (se 2+ animais)"; }
}
