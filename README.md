# Estante de Bolso ??

Aplicativo Android para organizar uma biblioteca pessoal. Permite cadastrar livros, acompanhar quais j� foram lidos e consultar um resumo da cole��o. Os dados s�o armazenados localmente no dispositivo com SQLite.

O projeto foi desenvolvido como atividade acad�mica para praticar desenvolvimento Android, persist�ncia de dados e organiza��o de c�digo em camadas.

## Funcionalidades

- Cadastro de livros com t�tulo, autor, ano de publica��o e situa��o de leitura.
- Valida��o dos campos obrigat�rios e do ano, que deve estar entre 1450 e o ano atual.
- Listagem em ordem alfab�tica, com indica��o visual de livros lidos e n�o lidos.
- Edi��o de um livro ao tocar no item da lista.
- Exclus�o ao manter o item pressionado e confirmar a a��o.
- Resumo com a quantidade total de livros, lidos e n�o lidos.
- Navega��o inferior entre as telas **Livros**, **Novo** e **Resumo**.

## Tecnologias

- Java e Android SDK
- SQLite e `SQLiteOpenHelper`
- AndroidX, RecyclerView e Material Components
- Gradle com Kotlin DSL e Gradle Wrapper

## Como executar

### Requisitos

- Android Studio compat�vel com a configura��o do projeto.
- Android SDK com a plataforma de compila��o 36.1; aceite a instala��o dos componentes solicitados pelo Android Studio.
- JDK 25 para o daemon do Gradle, conforme configurado em `gradle/gradle-daemon-jvm.properties` (o c�digo-fonte utiliza compatibilidade Java 11).
- Um dispositivo ou emulador com Android 7.0 (API 24) ou superior.

### Passos

1. Clone o reposit�rio:

   ```bash
   git clone https://github.com/eddyocn/EstanteDeBolso.git
   ```

2. No Android Studio, selecione **Open** e abra a pasta `EstanteDeBolso`.
3. Aguarde a sincroniza��o do Gradle e instale os componentes solicitados.
4. Inicie um emulador ou conecte um dispositivo Android e selecione **Run** para executar o aplicativo.

## Como usar

1. Na aba **Novo**, informe t�tulo, autor e ano e marque a op��o de leitura se j� tiver lido o livro. Salve o cadastro.
2. Na aba **Livros**, consulte a cole��o ou toque em um item para edit�-lo. Para excluir, mantenha o item pressionado e confirme.
3. Na aba **Resumo**, acompanhe as quantidades de livros cadastrados, lidos e n�o lidos.

## Organiza��o do projeto

```text
app/src/main/
��� java/com/example/bibliotecapessoal/
�   ��� adapter/       # Exibi��o dos livros no RecyclerView
�   ��� model/         # Modelo Livro
�   ��� persistencia/  # Banco SQLite e opera��es DAO
�   ��� ...            # Activities e navega��o
��� res/               # Layouts, textos, cores e �cones
��� AndroidManifest.xml
```

## Persist�ncia dos dados

O banco local `estante_de_bolso.db` armazena o identificador, t�tulo, autor, ano e situa��o de leitura de cada livro. `DbHelper` cria a tabela e `LivroDAO` concentra as opera��es de cadastro, atualiza��o, exclus�o, listagem e contagem.

A vers�o atual do banco � **1**. O m�todo `onUpgrade` cont�m um exemplo de migra��o que adiciona a coluna `nota` para vers�es anteriores � 2; essa coluna ainda n�o faz parte das funcionalidades atuais do aplicativo.

