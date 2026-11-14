# WorkHub · Sistema de Gestão de Coworking

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)
![Console](https://img.shields.io/badge/interface-console-4D4D4D)
![License](https://img.shields.io/badge/license-MIT-blue)

Sistema de console para administrar um espaço de coworking: cadastro de clientes e espaços, reservas com bloqueio de conflito de horário, serviços adicionais e relatórios de faturamento.

Projeto da disciplina de **Programação Orientada a Objetos** (Sistemas de Informação, IFMA), desenvolvido em equipe. O foco é aplicar os pilares da POO em Java puro, sem frameworks.

> 💡 A mesma arquitetura foi a base do [FitZone](https://github.com/ArthurMoreira79/FitZone), que evoluiu de um sistema de console como este até uma aplicação full stack com Spring Boot e React.

---

## Funcionalidades

- **Clientes:** cadastro com CPF, nome, e-mail e telefone. O CPF não pode se repetir.
- **Espaços:** cadastro e listagem de estações de trabalho, salas privadas, salas de reunião e auditórios.
- **Reservas:** o sistema calcula o valor pela duração e **não permite dois horários sobrepostos no mesmo espaço e dia**. Também dá para cancelar e listar reservas.
- **Serviços adicionais:** escolhidos ao fazer a reserva e somados ao valor total.
- **Relatórios:** reservas por cliente e faturamento total.
- **Persistência:** clientes, espaços e reservas ficam salvos em arquivos `.dat` entre uma execução e outra.

### Preços

| Espaço | Valor |
|---|---|
| Estação de Trabalho | R$ 50,00/h |
| Sala Privada | R$ 100,00/h |
| Sala de Reunião | R$ 150,00/h |
| Auditório | R$ 300,00/h |

| Serviço adicional | Valor |
|---|---|
| Café Premium | R$ 15,00 |
| Estacionamento | R$ 8,00/h |
| Locker | R$ 10,00 por unidade |
| Recebimento de Correspondência | R$ 20,00 |

As reservas são cobradas por hora completa, com mínimo de 1 hora.

---

## Conceitos de POO aplicados

- **Herança e classes abstratas:** `Espaco` é abstrata e define o que todo espaço tem (id, nome, valor por hora). `EstacaoTrabalho`, `SalaPrivada`, `SalaReuniao` e `Auditorio` herdam dela e implementam `getTipo()` e `getDescricaoCompleta()`.
- **Interfaces e polimorfismo:** `ServicoAdicional` é uma interface. Cada serviço calcula o próprio valor em `getValorTotal()`: o café tem preço fixo, o estacionamento cobra por hora e o locker por unidade. A reserva soma os serviços sem precisar saber o tipo de cada um.
- **Encapsulamento:** atributos privados, acesso por getters e setters, e preços como constantes (`static final`) dentro de cada classe.
- **Exceções personalizadas:** 7 exceções de domínio, como `ClienteJaCadastradoException`, `EspacoIndisponivelExcepiton` e `ReservaNaoEncontradaException`, para tratar cada erro com uma mensagem clara.
- **Separação em camadas:** a interface com o usuário (`Fronteira`) não acessa os dados direto. Ela passa pelo `AdministradorSistema`, que concentra as regras e usa os repositórios (`Controle`).
- **Serialização:** os repositórios gravam e leem os dados com `ObjectOutputStream` e `ObjectInputStream`.

```mermaid
classDiagram
    direction LR
    class Espaco {
        <<abstract>>
        -String id
        -String nome
        -double valorHora
        +getTipo()* String
        +getDescricaoCompleta()* String
    }
    class ServicoAdicional {
        <<interface>>
        +getDescricao() String
        +getValorTotal() double
    }
    class Reserva {
        -int id
        -LocalDate dataReserva
        -LocalTime horaInicio
        -LocalTime horaFim
        +calcularPrecoFinal() double
        +adicionarServico(ServicoAdicional)
    }
    class Cliente {
        -String cpf
        -String nome
        -String email
        -String telefone
    }

    Reserva "*" --> "1" Cliente
    Reserva "*" --> "1" Espaco
    Reserva "1" o-- "*" ServicoAdicional

    Espaco <|-- EstacaoTrabalho
    Espaco <|-- SalaPrivada
    Espaco <|-- SalaReuniao
    Espaco <|-- Auditorio

    ServicoAdicional <|.. CafePremium
    ServicoAdicional <|.. Estacionamento
    ServicoAdicional <|.. Locker
    ServicoAdicional <|.. RecebimentoCorrespondencia
```

---

## Estrutura do projeto

```
ProjetoWorkHub/
├── Main/          # Main.java: ponto de entrada
├── Fronteira/     # menus do console (principal, clientes, espaços, reservas, relatórios)
├── Controle/      # AdministradorSistema (regras) e repositórios com persistência em .dat
├── Entidades/     # Cliente, Reserva, espaços e serviços adicionais
└── Excecoes/      # exceções personalizadas
```

---

## Como rodar

**Pré-requisito:** JDK 17 ou mais novo.

Os arquivos usam o pacote `ProjetoWorkHub`, então a pasta do projeto precisa ter exatamente esse nome. Clone assim:

```bash
git clone https://github.com/ArthurMoreira79/ProjetoWorkHub.git ProjetoWorkHub
```

Depois, **a partir da pasta que contém `ProjetoWorkHub`** (não de dentro dela), compile e execute:

```bash
javac -d out -sourcepath . ProjetoWorkHub/Main/Main.java
java -cp out ProjetoWorkHub.Main.Main
```

Os arquivos `clientes.dat`, `espacos.dat` e `reservas.dat` são criados na pasta onde o programa foi executado. Para começar do zero, basta apagá-los.

> No Windows, se os acentos aparecerem errados no terminal, rode `chcp 65001` antes de executar.

### Menu principal

```
===== WORKHUB - MENU PRINCIPAL =====
1. Clientes
2. Espaços
3. Reservas e Serviços
4. Relatórios
0. Sair
Escolha:
```

Fluxo sugerido para testar: cadastre um cliente, cadastre um espaço, faça uma reserva adicionando serviços e depois tente reservar o mesmo espaço num horário que se sobrepõe ao primeiro. O sistema vai recusar.

---

## Equipe

| Membro | GitHub |
|---|---|
| Arthur Moreira | [@ArthurMoreira79](https://github.com/ArthurMoreira79) |
| Pedro Lukas | [@Pedrwsnk](https://github.com/Pedrwsnk) |

Distribuído sob a licença [MIT](LICENSE).
