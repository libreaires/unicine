// imports necessários:

import client.Aplicativo;
import servidor.Servidor;
import servidor.conta.tiers.Administrador;
import servidor.conta.tiers.Basic;
import servidor.content.Catalog;
import servidor.content.Episode;
import servidor.content.Filme;
import servidor.content.Seriado;

void main() {
    new Servidor("senha123"); // use uma senha BEM segura! tipo essa, bem segura né?
    Catalog catalog = Servidor.getConteudo();

    // Criando os filmes e as series
    Filme filme1 = new Filme("Look back", "Caralho negócio lindo da porra...", "Lindo.", 2021, "12", 2);
    Filme filme2 = new Filme("Star Wars III","Melhor filme de todos","Incrível",2005,"12",2);
    Seriado seriado1 = new Seriado("Loki", "A melhor coisa que a Marvel Studios já fez...", "Aura.", 2024, "14", 2);
    Seriado seriado2 = new Seriado("The big band theory","BAZINGA","Terror",2007,"12",12);
    Seriado seriado3 = new Seriado("Wanda Vision","É muito massa","Suspense",2021,"12",1);

    // Adicionando os filmes e as series no servidor
    catalog.add(filme1);
    catalog.add(filme2);
    catalog.add(seriado1);
    catalog.add(seriado2);
    catalog.add(seriado3);

    // Criando administrador e usuário quem pegou a referéncia?
    Administrador administrador = Administrador.criar("Michael","MichaelLegal@gmail.com","Escritoire123","senha123");
    Basic usuario = new Basic("Dwight","QueroSerChefe@yahoo.com","NinguémSaberáEstaSenha098");

    // Criando alguns episódios de duas series
    Episode episode14 = new Episode("A Aproximação de Einstein",14,25,3);
    Episode episode2 = new Episode("A Variante", 2, 54, 1);

    // adicionando um episodio diferente para duas series diferentes
    seriado1.add(episode14, administrador);
    seriado1.add(episode2, administrador);

    // as interações
    usuario.favoritar(filme2);
    usuario.comentar(filme2, 5, "Que filme perfeito!");

    // Definindo a conta atual
    Servidor.setConta(usuario);

    // Abrindo o aplicativo
    Aplicativo.open();
}