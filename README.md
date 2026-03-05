# 🚗 Generics + Classes Abstratas — Garagem de Carros

Exercício prático de **Java Generics** combinado com **Classes Abstratas**, simulando uma garagem que aceita qualquer tipo de carro ou pode ser especializada por marca.

---

## 📌 Conceitos Aplicados

| Conceito | Onde é usado |
|---|---|
| Classe Abstrata | `Carro` — base com métodos abstratos |
| Herança | `Toyota`, `BMW`, `Fiat` estendem `Carro` |
| Generics (`<T>`) | `Garagem<T extends Carro>` |
| Upper Bounded Wildcard | `T extends Carro` garante tipo seguro |
| Stream API | Filtros, ordenação e buscas na garagem |
| Optional | Retorno seguro de buscas |

---

## 🏗️ Estrutura do Projeto

```
carros-generics/
│
├── src/
│   └── main/
│       └── java/
│           └── com/carros/
│               │
│               ├── model/
│               │   ├── Carro.java          ← Classe abstrata base
│               │   ├── Toyota.java         ← Marca concreta (+ temHibrido)
│               │   ├── BMW.java            ← Marca concreta (+ serie)
│               │   └── Fiat.java           ← Marca concreta (+ temTurbo)
│               │
│               ├── garage/
│               │   └── Garagem.java        ← Classe genérica <T extends Carro>
│               │
│               └── Main.java               ← Ponto de entrada
│
└── pom.xml
```

---

## 🧩 Arquitetura

### Classe Abstrata `Carro`

Define o contrato que todas as marcas devem seguir. Atributos comuns ficam aqui; comportamentos específicos são delegados às subclasses via métodos abstratos.

```java
public abstract class Carro {
    // Atributos comuns a todo carro
    private String modelo;
    private int ano;
    private double preco;
    private String cor;

    // Obrigatório em cada marca
    public abstract String getMarca();
    public abstract void exibirFicha();

    // Comportamento compartilhado
    public void ligar() { ... }
}
```

### Classes Concretas (Marcas)

Cada marca estende `Carro` e adiciona seus próprios atributos:

```
Carro (abstrata)
 ├── Toyota  →  + temHibrido: boolean
 ├── BMW     →  + serie: String
 └── Fiat    →  + temTurbo: boolean
```

### Classe Genérica `Garagem<T extends Carro>`

O `T extends Carro` é o **upper bounded wildcard** — garante que apenas `Carro` ou subclasses podem ser usados, dando acesso a todos os métodos da classe base sem cast.

```java
// Garagem genérica — aceita qualquer carro
Garagem<Carro> garagemGeral = new Garagem<>("Geral");
garagemGeral.adicionar(new Toyota(...));
garagemGeral.adicionar(new BMW(...));
garagemGeral.adicionar(new Fiat(...));

// Garagem especializada — só aceita Toyota
// Permite acessar isTemHibrido() sem cast!
Garagem<Toyota> garagemToyota = new Garagem<>("Toyota");
garagemToyota.adicionar(new Toyota(...));
```

---

## ▶️ Como Executar

### Pré-requisitos

- Java 17+
- Maven 3.8+

### Comandos

```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/carros-generics.git
cd carros-generics

# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="com.carros.Main"

# Rodar os testes
mvn test
```

### Output esperado

```
✅ Toyota Corolla (2023) - R$ 145000,00 adicionado à garagem [Garagem Geral]
✅ BMW 320i (2024) - R$ 320000,00 adicionado à garagem [Garagem Geral]
...

🔋 Toyotas Híbridas:
   → RAV4 (2024)
   → Camry (2024)

💎 Carro mais valioso: BMW M5 (2024) - R$ 890000,00
💰 Valor total da garagem: R$ 1906000,00

🔍 Carros da marca BMW:
   → BMW 320i (2024) - R$ 320000,00
   → BMW M5 (2024) - R$ 890000,00

📈 Ordenado por preço (menor → maior):
   → Fiat Strada (2022) - R$ 75000,00
   → Fiat Pulse (2023) - R$ 98000,00
   ...
```

---

## 💡 Por que Generics aqui?

Sem Generics, a garagem seria `List<Carro>` e você perderia o tipo específico ao recuperar um item — precisando de cast manual e arriscando `ClassCastException`.

```java
// ❌ Sem Generics — cast manual e inseguro
List<Carro> lista = new ArrayList<>();
Toyota t = (Toyota) lista.get(0); // pode lançar ClassCastException!

// ✅ Com Generics — tipo garantido em compile time
Garagem<Toyota> garagem = new Garagem<>("Toyota");
Toyota t = garagem.getCarros().get(0); // seguro, sem cast!
```

---

## 📚 Referências

- [Oracle Docs — Generics](https://docs.oracle.com/javase/tutorial/java/generics/index.html)
- [Baeldung — Java Generics](https://www.baeldung.com/java-generics)
- [Oracle Docs — Abstract Classes](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html)