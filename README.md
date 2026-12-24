# Luma Companion — Minecraft Java 1.21.1 / Fabric

Projeto-fonte de um mod experimental que adiciona Luma, uma companheira NPC com textos em português brasileiro.

## Recursos incluídos

- NPC Luma invocada pelo comando `/luma spawn`.
- Diálogos em pt-BR, com personalidade brincalhona e respostas tsundere.
- Afinidade de 0 a 100, salva no mundo.
- Presentes aceitos: flores, biscoito e bolo.
- Rubor representado por partículas de coração e partículas felizes.
- Segue o jogador; pode ficar parada com `/luma stay` e voltar a seguir com `/luma follow`.
- Ajuda a combater criaturas hostis próximas; quando percebe que o jogador foi atacado, reage e ganha um pequeno bônus de afinidade.
- `/luma status` mostra a afinidade; `/luma remove` remove a companheira.
- Ao dormir, Luma deseja boa noite se estiver por perto. Ela fica ao lado, não divide a cama.

## Limitações desta versão

- O modelo visual usa o modelo/textura vanilla de aldeão como placeholder; a personagem ainda não tem skin própria.
- Não há voz gravada/TTS nesta versão.
- O rubor é sinalizado por partículas, não por uma textura facial animada.
- O NPC não aparece naturalmente: use `/luma spawn`.
- Projeto-fonte ainda precisa ser compilado e testado no ambiente de Minecraft/Fabric antes de ser distribuído como `.jar`.

## Dependências

- Minecraft Java 1.21.1
- Fabric Loader 0.16.5 ou superior
- Fabric API `0.116.19+1.21.1`
- Java JDK 21
- Gradle 8.8 (ou versão compatível com Fabric Loom 1.7.4)

## Compilar

Em um computador com Java 21 e Gradle instalados, dentro desta pasta, execute:

```bash
gradle build
```

O `.jar` será criado em `build/libs/`.

## Instalar no Mojo Launcher

Depois de compilar, copie `luma-companion-1.21.1-1.0.0.jar` para a pasta `mods` da instância Minecraft 1.21.1 com Fabric. Instale também o Fabric API compatível com 1.21.1 na mesma pasta. Inicie a instância usando Fabric.

## Observação de compatibilidade

O código foi escrito usando Yarn `1.21.1+build.3` e Fabric API `0.116.19+1.21.1`. O ambiente de criação desta sessão não tem acesso aos repositórios Maven/Gradle, então a compilação não pôde ser executada aqui. Trate esta entrega como projeto-fonte, não como `.jar` já validado.
