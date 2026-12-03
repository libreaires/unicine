# Unicine
versão 0.2.60a

A estrutura do backend já está basicamente feita,
Agora só falta o aplicativo.

Porém, o back deve ter muito bug ainda, então se puderem, usem o ```src/servidor.java``` para testar o funcionamento.

Ainda irei comentar e estruturar tudo direitinho, talvez até hoje mesmo eu mande outra versão já toda comentada...

Mas se quiserem podem ir no ```src/app.java``` para testar o aplicativo, ainda num tem nada...

# Sobre a biblioteca

Para usar a biblioteca OpenJFX, preparei duas formas:

## ```VS Code```

Caso esteja no VS Code, talvez já esteja funcionando, se estiver no Windows.

Caso não, vá em ```.vscode/settings.json``` e troque onde diz ```"lib/windows/*.jar"``` por ```"lib/linux/*.jar"``` ou ```"lib/macOS/*.jar"```, dependendo de seu sistema;

## ```IntelliJ```

Agora, caso esteja no IntelliJ Idea, faça os seguintes passos:

1. No menu superior do IntelliJ, clique em ```File``` (```Arquivo```) e selecione ```Project Structure``` (```Estrutura do Projeto```).
2. Na janela que se abrir, clique em ```Modules``` (```Módulos```) na barra lateral esquerda.
3. Clique na aba ```Dependencies``` (```Dependências```) que fica no topo/centro da janela.
4. Clique no ícone de ```+``` (mais) no canto direito e selecione ```JARs``` or ```Directories``` (```JARs``` ou ```Diretórios```).
5. Navegue até a pasta do projeto, entre na pasta ```lib/``` e selecione apenas a subpasta correspondente ao sistema operacional dele (por exemplo, selecione a pasta ```windows``` se ele estiver no Windows).
6. Clique em ```OK``` e depois em ```Apply``` (```Aplicar```).