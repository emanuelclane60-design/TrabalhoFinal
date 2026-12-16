# TrabalhoFinal

Informação do aluno e do projeto

Aluno : Emanuel da Costa Lopes

Turma : GW101662

Tema do projeto : um aplicativo para anotar tentativas, estratégias e dificuldades em boss fights

---Requisitos Funcionais---

RF01 : O app deve salvar as informações enviadas pelo usuário

RF02 : O app deve permitir a remoção dos dados enviados pelo usuário

RF03 : O app deve permitir cadastrar um boss novo

RF04 : O app deve exibir informações cadastradas do boss selecionado

RF05 : O app deve listar os bosses cadastrados

RF06 : O app deve conferir se todos os dados foram cadastrados

RF07 : O app deve permitir edição dos bosses cadastrados

---Matriz de Rastreabilidade---

Requisito Funcional/Informação/Arquivo/Teste

RF01/Salvar as informações enviadas pelo usuario/`Editor`,`BossDAO`,`BancoHelper`,`Boss`/Teste concluido

RF02/Apagar as informações enviadas pelo usuario/`BossAdapter`, `BossDAO`, `MainActivity`/Teste concluido

RF03/Cadastrar as informações de um Boss novo/`Editor`, `BossValidator`, `BossDAO`, `Boss`/Teste concluido

RF04/Exibir as informações enviadas pelo usuário/`BossAdapter`, `Editor`, `BossDAO`/Teste concluido

RF05/Listar as informações passadas pelo usuario/`MainActivity`, `BossAdapter`, `BossDAO`/Teste concluido

RF06/Validar as informações passadas pelo usuário/`BossValidator`, `DadosInvalidosException`, `Editor`/Teste concluido

RF07/Editar as informações passadas pelo usuário/'`Editor`, `BossValidator`, `BossDAO`, `Boss`,`BossValidator`/Teste concluido

---Erros durante a produção---

Meu principal inimigo foi o frontend, onde eu esqueci varias vezes de arrumar as contraint e ficava confuso quando os dados apareciam tudo num cantinho

<img width="337" height="751" alt="image" src="https://github.com/user-attachments/assets/ffc0d9ca-3ae4-4c4f-831b-62ece541d30c" />

Durante a parte da programação a lista original não estava carregando, tudo por que eu esqueci de arrumar 3 linhas de codigo

<img width="368" height="451" alt="image" src="https://github.com/user-attachments/assets/ad756590-973d-4a68-b5a9-0ddd19ffbfed" />

o botão para editar as informações levava para a mesma pagina do cadastro de novos bosses ao inves de atualizar os bosses ja existente, isso por causa do jeito que a intent foi programada

--Correção com o depurador--

<img width="946" height="199" alt="image" src="https://github.com/user-attachments/assets/d8ff61fb-8c15-4af8-b6d4-da612573ac7b" />

o código deveria passar o valor da bossID e o editor ler esse ID e seguir para edição, como não passava nada, ele assumia o id padrão(-1) e seguia para criação de um novo boss


---Como Rodar o App---

para utilizar o aplicativo é bastante simples

Interface principal

<img width="373" height="817" alt="image" src="https://github.com/user-attachments/assets/410fa69b-09ae-413a-9d0e-6971111e019a" />

aqui você consegue adicionar, remover e editar os bosses ja cadastrados

interface de cadastro de bosses

<img width="373" height="705" alt="image" src="https://github.com/user-attachments/assets/9879fd9f-452c-4c23-bc5c-0a03da0f3f61" />

aqui você deve preencher cada espaço para cadastrar seu boss, caso algum espaço fique vazio um pop up informa qual foi

Interface com os dados cadastrados

<img width="373" height="683" alt="image" src="https://github.com/user-attachments/assets/28090d7b-eaa9-492b-ba1d-9063aa75a61a" />

Interface com o boss adicionado

<img width="373" height="788" alt="image" src="https://github.com/user-attachments/assets/73466446-ebf0-40b3-b831-1bb5e4faa60a" />

Interface para a edição das informações

<img width="373" height="685" alt="image" src="https://github.com/user-attachments/assets/701bf1f9-d791-4740-8a53-96e1db8ed593" />

Interface atualizada com as novas informações

<img width="379" height="809" alt="image" src="https://github.com/user-attachments/assets/25670a04-d30c-468b-9451-02221d998cb0" />


---Aparência do aplicativo no inicio do projeto---

ideia que eu pretendia usar de base feita com vibe code

<img width="455" height="754" alt="image" src="https://github.com/user-attachments/assets/18e80a77-c31c-494a-a12f-e58204ef6107" />

primeira tentativa para fazer a interface, eu pensei em usar vermelho e preto

<img width="461" height="786" alt="image" src="https://github.com/user-attachments/assets/807c9a75-f261-4242-8b82-adb0ded53637" />

Contraint mal utilizada
<img width="475" height="736" alt="image" src="https://github.com/user-attachments/assets/8333aa82-618e-4452-b270-01eaa6f00a4c" />

Projeto antes da implementação do RecycleView
<img width="400" height="837" alt="image" src="https://github.com/user-attachments/assets/242501b8-839b-4f96-b809-ee1a5956de36" />



















