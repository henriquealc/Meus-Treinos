**Meus Treinos**

Aplicativo Android para registrar treinos de academia e acompanhar a evolução das cargas. Trabalho da disciplina de Fundamentos do Desenvolvimento Mobile (UNINTER).

**Identificação**

* Autor: Aluizio Henrique
* RU: 5209545
* Disciplina: Fundamentos do Desenvolvimento Mobile (Prof. Pedro Henrique Flores)

**Problema e objetivo**

Quem treina precisa lembrar quanto peso usou da última vez para tentar progredir. O app guarda cada exercício realizado (peso, repetições e calorias gastas) e mostra o último peso usado assim que o exercício é digitado.


**Funcionalidades**

* Histórico: lista os treinos registrados, do mais recente para o mais antigo, com uma mensagem quando a lista está vazia.
* Novo registro: cadastro de exercício, peso (kg), repetições e calorias gastas (kcal), com validação dos campos e mensagens de erro.
* Último peso: ao digitar o exercício, o app consulta o registro mais recente dele e exibe o peso usado.
* Persistência: os dados ficam salvos no aparelho com Room e continuam disponíveis depois de fechar e reabrir o app.

**Tecnologias**

* Kotlin 2.2.10
* Jetpack Compose com Material 3 (Compose BOM 2026.02.01)
* ViewModel e StateFlow
* Room 2.8.5, com KSP 2.3.11
* Android Gradle Plugin 9.5.3
* minSdk 26 (Android 8.0), targetSdk 37

**Organização do código**

* model: RegistroTreino (entidade que vira a tabela do banco)
* data: RegistroDao, AppDatabase e RegistroRepository
* ui: TreinosViewModel e Formatadores
* ui/telas: TelaHistorico e TelaNovoRegistro
* MainActivity: navegação entre as telas e ligação com o ViewModel

Fluxo de dados: Tela -> ViewModel -> Repository -> DAO -> Room.

**Como abrir e executar**

* Instale o Android Studio (versão estável recente, compatível com o Android Gradle Plugin 9.5).
* Clone o repositório: git clone https://github.com/henriquealc/Meus-Treinos.git
* No Android Studio, use File > Open e selecione a pasta do projeto. Aguarde a sincronização do Gradle (na primeira vez baixa as dependências, então é preciso internet).
* Escolha um emulador com Android 8.0 (API 26) ou superior, ou um celular com a depuração USB ativada.
* Clique em Run.

O app não usa internet, contas, chaves ou permissões especiais. Todos os dados ficam apenas no aparelho.

**Como testar**

* Abra o app: o Histórico aparece vazio, com a mensagem "Nenhum treino registrado ainda".
* Toque em + e salve um registro com dados válidos: ele aparece no topo do Histórico.
* Cadastre o mesmo exercício de novo: a tela mostra o último peso usado.
* Tente salvar com campo vazio ou peso inválido: o app mostra a mensagem de erro.
* Feche o app por completo e abra de novo: os registros continuam na lista.

**Dados de exemplo**

Os registros usados nos testes e nas capturas de tela são fictícios.