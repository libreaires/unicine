# Unicine
```versão r0.9.86```

### Um pouco mais sobre a criação...

Aqui, a gente tem o aplicativo. Se a gente dá play no projeto, abre-se o aplicativo no menu de login.
Você pode colocar as credenciais. Se você não colocar as informações todas, vai dar uma exceção, uma exceção com mensagem: ```"Tente novamente"```.
E também vai dar exceção se você não colocar um e-mail válido, que não tenha o ```"@"```

Temos também a página inicial (```Homepage.java```), que ele pega os filmes que estão no catálogo, na lista de filmes.
É possível você escolher também se você vai mostrar filmes ou séries. Tem o destaque e tem como você editar. Vai pedir a senha.
Coloca-se a senha que foi definida aqui na hora da criação do objeto servidor. Cadê? Main. Aqui.

No ```src/main.java``` ou na página de ```Editar```, você pode criar os filmes, séries e criar contas.

Esse aplicativo ainda tem algumas coisas faltando, mas a base toda já foi feita. Tá aqui apenas faltando a descrição dos filmes/seriados

Temos em ```Page``` a classe abstrata, que é a classe página. Aqui só define-se o estilo dos botões e *fields* de texto.

## Como usar...

É só rodar o ```src/main.java```

Para interagir com o projeto por meio do ```main.java```, aqui está um exemplo:

```java
/* src/main.java */

/* aqui seria um exemplo de interação
com a estrutura do projeto... */

// imports necessários...
import client.*;
import servidor.*;
import servidor.conta.tiers.*;
import servidor.content.*;

void main() {

    // criando o backend
    new Servidor("senha123"); // use uma senha BEM segura! tipo essa, bem segura né?
    Catalog catalog = Servidor.getConteudo();

    // Criando os filmes e as series
    Filme filme1 = new Filme("Look back", "Caraca que negócio lindo vei...", "Lindo.", 2021, "12", 2);
    Filme filme2 = new Filme("Star Wars III","Melhor filme de todos.","Incrível",2005,"12",2);
    Seriado seriado1 = new Seriado("Loki", "A melhor coisa que a Marvel Studios já fez...", "Aura.", 2024, "14", 2);
    Seriado seriado2 = new Seriado("The big band theory","BAZINGA!","Terror",2007,"12",12);
    Seriado seriado3 = new Seriado("Wanda Vision","É muito massa :)","Suspense",2021,"12",1);

    // Adicionando os filmes e as series no servidor
    catalog.add(filme1);
    catalog.add(filme2);
    catalog.add(seriado1);
    catalog.add(seriado2);
    catalog.add(seriado3);

    // Criando administrador e usuário quem pegou a referéncia?
    Admin admin = Admin.criar("Michael","MichaelLegal@gmail.com","Escritório123","senha123");
    Basic usuario = new Basic("Dwight","QueroSerChefe@yahoo.com","NinguémSabeEssaSenha098");

    // Criando alguns episódios de duas series
    Episode episode14 = new Episode("A Aproximação de Einstein",14,25,3);
    Episode episode2 = new Episode("A Variante", 2, 54, 1);

    // adicionando um episodio diferente para duas series diferentes
    seriado1.add(episode14, admin);
    seriado1.add(episode2, admin);

    // as interações
    usuario.favoritar(filme2);
    usuario.comentar(filme2, 5, "Que filme perfeito!");

    // Definindo a conta atual
    Servidor.setConta(usuario);

    // Abrindo o aplicativo...
    Aplicativo.open();
    
}
```

## Dependências:

O Backend de toda a lógica do programa usa apenas Java nativo, porêm, o frontend (o Aplicativo), é necessário a biblioteca ```JavaFX```