package repository;

import model.Emprestimo;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoRepository {
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void adicionar(Emprestimo e) {
        emprestimos.add(e);
    }

    public List<Emprestimo> listar() {
        return emprestimos;
    }
}