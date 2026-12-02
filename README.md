# Estante de Bolso 📚

Aplicativo Android para organizar uma biblioteca pessoal. Permite cadastrar livros, acompanhar quais já foram lidos e consultar um resumo da coleção. Os dados são armazenados localmente no dispositivo com SQLite.

O projeto foi desenvolvido como atividade acadêmica para praticar desenvolvimento Android, persistência de dados e organização de código em camadas.

## Funcionalidades

- Cadastro de livros com título, autor, ano de publicação e situação de leitura.
- Validação dos campos obrigatórios e do ano, que deve estar entre 1450 e o ano atual.
- Listagem em ordem alfabética, com indicação visual de livros lidos e não lidos.
- Edição de um livro ao tocar no item da lista.
- Exclusão ao manter o item pressionado e confirmar a ação.
- Resumo com a quantidade total de livros, lidos e não lidos.
- Navegação inferior entre as telas **Livros**, **Novo** e **Resumo**.

## Tecnologias

- Java e Android SDK
- SQLite e `SQLiteOpenHelper`
- AndroidX, RecyclerView e Material Components
- Gradle com Kotlin DSL e Gradle Wrapper

## Como executar

### Requisitos

- Android Studio compatível com a configuração do projeto.
- Android SDK com a plataforma de compilação 36.1; aceite a instalação dos componentes solicitados pelo Android Studio.
- JDK 25 para o daemon do Gradle, conforme configurado em `gradle/gradle-daemon-jvm.properties` (o código-fonte utiliza compatibilidade Java 11).
- Um dispositivo ou emulador com Android 7.0 (API 24) ou superior.

### Passos

1. Clone o repositório:

   ```bash
   git clone https://github.com/eddyocn/EstanteDeBolso.git
   ```

2. No Android Studio, selecione **Open** e abra a pasta `EstanteDeBolso`.
3. Aguarde a sincronização do Gradle e instale os componentes solicitados.
4. Inicie um emulador ou conecte um dispositivo Android e selecione **Run** para executar o aplicativo.

## Como usar

1. Na aba **Novo**, informe título, autor e ano e marque a opção de leitura se já tiver lido o livro. Salve o cadastro.
2. Na aba **Livros**, consulte a coleção ou toque em um item para editá-lo. Para excluir, mantenha o item pressionado e confirme.
3. Na aba **Resumo**, acompanhe as quantidades de livros cadastrados, lidos e não lidos.

## Organização do projeto

```text
app/src/main/
├── java/com/example/bibliotecapessoal/
│   ├── adapter/       # Exibição dos livros no RecyclerView
│   ├── model/         # Modelo Livro
│   ├── persistencia/  # Banco SQLite e operações DAO
│   └── ...            # Activities e navegação
├── res/               # Layouts, textos, cores e ícones
└── AndroidManifest.xml
```

## Persistência dos dados

O banco local `estante_de_bolso.db` armazena o identificador, título, autor, ano e situação de leitura de cada livro. `DbHelper` cria a tabela e `LivroDAO` concentra as operações de cadastro, atualização, exclusão, listagem e contagem.

A versão atual do banco é **1**. O método `onUpgrade` contém um exemplo de migração que adiciona a coluna `nota` para versões anteriores à 2; essa coluna ainda não faz parte das funcionalidades atuais do aplicativo.
