AppAp2

Aplicativo Android que guia o usuário por perguntas simples para descobrir seu perfil de investidor (conservador, moderado ou arrojado), mostrando resumo das respostas e permitindo compartilhar o resultado.

Fluxo do sistema:
- `MainActivity`: tela de boas-vindas com imagem, textos e botão “Começar”. Usa Intent explícita para abrir `PersonalInfoActivity`.
- `PersonalInfoActivity`: captura nome, idade e horizonte via `EditText` e `Spinner`. Ao tocar em “Ir para perguntas” cria um `Intent` explícito para `QuizActivity`, anexando os dados com `IntentKeys`.
- `QuizActivity` hospeda `QuizFragment`. O fragmento exibe perguntas com `RadioButton`, `CheckBox` e `Switch`; o Activity injeta o fragmento (FragmentManager) e pede as respostas ao tocar em “Ver resumo”. As respostas são convertidas em `QuizResponses` e o score é calculado.
- `SummaryActivity` mostra dados pessoais + respostas do quiz, confirmando se está tudo certo. O botão “Calcular Perfil” calcula o perfil final pelo `InvestorProfileCalculator` e chama `ResultActivity`.
- `ResultActivity` apresenta o perfil calculado e permite compartilhar usando Intent implícita (`ACTION_SEND`), para que o usuário escolha o app de destino (WhatsApp, email etc.).

Funcionamento detalhado:
- Navegação entre telas: `Intent` explícita sempre que troca de Activity (1→2→3→4→5). Para compartilhar, usa Intent implícita (`ACTION_SEND`).
- Tipos de componentes: cada tela inclui TextView, EditText, Button, ImageView, Spinner, CheckBox, RadioButton, Switch e layouts com ConstraintLayout/ScrollView para mostrar domínio em diferentes Views.
- Paleta de cores: segue o padrão XP Investimentos. Fundo e barras em preto (`#000000`), textos principais em branco (`#FFFFFF`), destaques e botões em amarelo XP (`#FEC601`) e detalhes em cinzas (`#333333`, `#666666`, `#E0E0E0`). Tudo configurado via `colors.xml` e aplicado em `themes.xml`.
- Pontuação: `InvestorProfileCalculator` soma o resultado com base no risco (peso maior para “Alta volatilidade”), investimentos (cripto recebe peso 2) e presença de reserva (bônus de 2 pontos). Faixas finais: até 5 = conservador, 6 a 9 = moderado, 10+ = arrojado. Ajustar o perfil exige mudar apenas essa classe.

Guia explicativo do código:
- `IntentKeys`: centraliza as chaves usadas para enviar extras entre Activities.
- `InvestorProfileCalculator`: contém enums (`RiskTolerance`, `InvestmentType`) e funções que calculam score e perfil final. É a camada de lógica de negócio.
- `QuizFragment`: encapsula a UI das perguntas, coleta as respostas e monta `QuizResponses`.
- `QuizActivity`, `SummaryActivity`, `ResultActivity` e `PersonalInfoActivity`: cuidam da navegação e exibem cada etapa do funil.
- Layouts em `res/layout`: cada Activity tem um arquivo com IDs intuitivos. `fragment_quiz.xml` concentra as Views solicitadas pelo professor.
- `strings.xml` e `arrays.xml`: definem textos e opções do Spinner, facilitando manutenção e internacionalização.

Como rodar:
1. Abra o projeto no Android Studio (Ladybug+).
2. Sincronize as dependências e conecte um dispositivo ou inicie um emulador.
3. Execute `./gradlew assembleDebug` ou use o botão “Run” do Android Studio para instalar o app.
