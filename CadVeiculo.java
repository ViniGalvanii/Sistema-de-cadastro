import java.util.ArrayList;
import java.util.List;

List<String> veiculos = new ArrayList<>();

void main() {
    IO.println("Bem vindo ao Sistema CadVeiculos");
    String menu = """
            MENU DE OPÇÕES
            1 - Cadastrar Veículo
            2 - Listar Veículos
            3 - Buscar Veículo
            4 - Editar Veículo
            5 - Remover Veículo por Índice
            6 - Remover Veículo por Nome
            0 - Sair
            """;
    int opcao;
    do {
        IO.println(menu);
        opcao = Input.scanint("Digite a opção desejada: ");
        switch (opcao) {
            case 1 -> {
                cadastrar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 2 -> {
                listar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 3 -> {
                buscar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 4 -> {
                editar();
                IO.readln("Pressione Enter para Continuar");
            }
            case 5 -> {
                excluirPorIndice();
                IO.readln("Pressione Enter para Continuar");
            }
            case 6 -> {
                excluirPorNome();
                IO.readln("Pressione Enter para Continuar");
            }
            case 0 -> IO.println("Volte sempre!!!");
            default -> {
                IO.println("Opção Inválida");
                IO.readln("Pressione Enter para Continuar");
            }
        }
    } while (opcao != 0);
}


void cadastrar() {
    String veiculo = IO.readln("Digite o nome do novo veículo: ");
    veiculo = veiculo.trim();
    if (veiculo.isEmpty()) {
        IO.println("Nome do veículo inválido!");
        return;
    }
    if (existeNaLista(veiculo)) {
        IO.println("Veículo já cadastrado!");
        return;
    }
    veiculos.add(veiculo);
    IO.println("Veículo cadastrado com sucesso!");
}


void listar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia.");
        return;
    }
    ordenar();
    IO.println("Total de veículos cadastrados: " + veiculos.size());
    for (int i = 1; i <= veiculos.size(); i++) {
        IO.println(i + " - " + veiculos.get(i - 1));
    }
}


void buscar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia.");
        return;
    }
    String nome = IO.readln("Digite o nome do veículo a buscar: ").trim();
    IO.println("Total de veículos cadastrados: " + veiculos.size());
    if (existeNaLista(nome)) {
        IO.println("Veículo \"" + nome + "\" encontrado na lista!");
    } else {
        IO.println("Veículo \"" + nome + "\" não encontrado.");
    }
}


void editar() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia.");
        return;
    }
    listar();
    int indice = Input.scanint("Digite o índice do veículo a editar: ");
    if (indice < 1 || indice > veiculos.size()) {
        IO.println("Índice inválido!");
        return;
    }
    String novoNome = IO.readln("Digite o novo nome do veículo: ").trim();
    if (novoNome.isEmpty()) {
        IO.println("Nome do veículo inválido!");
        return;
    }
    if (existeNaLista(novoNome)) {
        IO.println("Já existe um veículo com esse nome!");
        return;
    }
    veiculos.set(indice - 1, novoNome);
    IO.println("Veículo editado com sucesso!");
}


void excluirPorIndice() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia.");
        return;
    }
    listar();
    int indice = Input.scanint("Digite o índice do veículo a ser removido: ");
    if (indice < 1 || indice > veiculos.size()) {
        IO.println("Índice inválido!");
        return;
    }
    veiculos.remove(indice - 1);
    IO.println("Veículo removido com sucesso!");
}


void excluirPorNome() {
    if (veiculos.isEmpty()) {
        IO.println("A lista está vazia.");
        return;
    }
    String nome = IO.readln("Digite o nome do veículo a ser removido: ").trim();
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            veiculos.remove(i);
            IO.println("Veículo removido com sucesso!");
            return;
        }
    }
    IO.println("Veículo \"" + nome + "\" não encontrado.");
}


boolean existeNaLista(String nome) {
    for (int i = 0; i < veiculos.size(); i++) {
        if (veiculos.get(i).equalsIgnoreCase(nome)) {
            return true;
        }
    }
    return false;
}

void ordenar() {
    for (int i = 0; i < veiculos.size() - 1; i++) {
        for (int j = 0; j < veiculos.size() - 1 - i; j++) {
            if (veiculos.get(j).compareToIgnoreCase(veiculos.get(j + 1)) > 0) {
                String aux = veiculos.get(j);
                veiculos.set(j, veiculos.get(j + 1));
                veiculos.set(j + 1, aux);
            }
        }
    }
}