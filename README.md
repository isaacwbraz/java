# 🎵 Sistema de Streaming de Música

Sistema desenvolvido em Java para gerenciamento de serviços de streaming, permitindo o cadastro de usuários, criação de playlists e reprodução de mídias com diferentes níveis de acesso (Free e Premium).

## 📋 Funcionalidades
*   **Gestão de Usuários:** Cadastro de usuários nos planos Free e Premium.
*   **Sistema de Playlists:** Criação de playlists personalizadas e automáticas (Mix por gênero).
*   **Reprodução de Mídia:** Controle de execução (reproduzir, pausar, parar) para músicas e playlists.
*   **Modo Offline:** Funcionalidade de download de músicas exclusiva para usuários Premium.
*   **Estatísticas ADM:** Painel para visualização de métricas do sistema, como total de usuários e engajamento por plano.
*   **Histórico:** Registro de músicas ouvidas para cada usuário.

## 🏗️ Arquitetura
O projeto foi estruturado utilizando os pilares da Programação Orientada a Objetos (POO):
*   **Encapsulamento:** Uso de modificadores de acesso e métodos getters/setters para proteção de dados.
*   **Herança:** Especialização de usuários através das classes `UsuarioFree` e `UsuarioPremium`.
*   **Polimorfismo:** Implementação de comportamentos específicos para métodos de reprodução e menus.
*   **Interfaces:** Uso de contratos (`Reproduzivel` e `Baixavel`) para padronizar comportamentos entre diferentes pacotes (modelo e servico).
*   **Organização de Pacotes:** 
    *   `principal`: Contém a classe main e lógica de interface.
    *   `modelo`: Classes de entidade (Musica, Playlist, Usuario).
    *   `servico`: Definição das interfaces do sistema.

## 🚀 Como Executar
1. Certifique-se de ter o JDK 17 ou superior instalado.
2. Clone o repositório ou baixe os arquivos fonte.
3. Abra o projeto em sua IDE (recomendado VS Code com Java Extension Pack).
4. Compile e execute a classe `StreamingMusicaOO.java` localizada no pacote `src.br.com.streaming.principal`.

## 👤 Autor
- **Nome:** Isaac William Braz
- **RA:** 44185227

## 📅 Histórico (Checkpoints)
1. **CP1** - Lógica, Métodos e Arrays;
2. **CP2** - Classes e Objetos;
3. **CP3** - Encapsulamento e Construtores;
4. **CP4** - Herança, Sobrecarga e Sobrescrita;
5. **CP5** - Polimorfismo e Classes Abstratas;
6. **CP6** - Interfaces e Versão Final.