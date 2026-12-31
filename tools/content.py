# Conteudo do curso. Formatos:
#   PICTURE   -> "emoji word traducao com artigo"
#   COMPLETE  -> "frase com ___|certa|errada|errada|errada|traducao|explicacao"
#   TRANSLATE -> "frase em ingles|certa|errada|errada|errada|explicacao"

def rows(text):
    return [line.split("|") for line in text.strip().split("\n")]

def pics(text):
    return [line.split(" ", 2) for line in text.strip().split("\n")]

PHASES = [
("BEGINNER", "Animais", "🐾", "PICTURE", pics("""
🐶 dog um cachorro
🐱 cat um gato
🐟 fish um peixe
🐦 bird um pássaro
🐴 horse um cavalo
🐮 cow uma vaca
🐷 pig um porco
🐭 mouse um rato
🐰 rabbit um coelho
🦁 lion um leão""")),
("BEGINNER", "Comidas", "🍎", "PICTURE", pics("""
🍎 apple uma maçã
🍌 banana uma banana
🍞 bread um pão
🧀 cheese um queijo
🥚 egg um ovo
🍚 rice arroz
🥛 milk leite
🍊 orange uma laranja
🍇 grape uma uva
🥕 carrot uma cenoura""")),
("BEGINNER", "Verbo to be", "👋", "COMPLETE", rows("""
I ___ a student.|am|is|are|be|Eu sou estudante.|Com I, usa-se am.
She ___ my sister.|is|am|are|be|Ela é minha irmã.|Com she, usa-se is.
You ___ very kind.|are|is|am|be|Você é muito gentil.|Com you, usa-se are.
We ___ at school.|are|is|am|be|Nós estamos na escola.|Com we, usa-se are.
It ___ cold today.|is|are|am|be|Está frio hoje.|Com it, usa-se is.
They ___ not here.|are|is|am|be|Eles não estão aqui.|Com they, usa-se are.
___ you tired?|Are|Is|Am|Be|Você está cansado?|Na pergunta, o verbo vem antes do sujeito.
My parents ___ doctors.|are|is|am|be|Meus pais são médicos.|Sujeito no plural pede are.
The door ___ open.|is|are|am|be|A porta está aberta.|Sujeito no singular pede is.
I ___ not hungry.|am|is|are|do|Eu não estou com fome.|A negação é am not.""")),
("BEGINNER", "Cumprimentos", "💬", "TRANSLATE", rows("""
Good morning!|Bom dia!|Boa noite!|Boa tarde!|Até logo!|Morning é manhã.
Good night!|Boa noite (ao se despedir)!|Bom dia!|Boa sorte!|Bom apetite!|Good night é usado na despedida.
How are you?|Como você está?|Quem é você?|Quantos anos você tem?|Onde você está?|How are you pergunta como a pessoa está.
What is your name?|Qual é o seu nome?|Qual é a sua idade?|Onde você mora?|Este é o seu nome.|Name é nome.
Nice to meet you.|Prazer em conhecer você.|Bom te ver de novo.|Até a próxima.|Que dia bonito.|Usado ao conhecer alguém.
Thank you very much.|Muito obrigado.|De nada.|Com licença.|Me desculpe.|Thank you é obrigado.
You are welcome.|De nada.|Você chegou.|Seja rápido.|Muito obrigado.|É a resposta a thank you.
Excuse me.|Com licença.|Me esqueça.|Até amanhã.|Boa viagem.|Serve para chamar atenção ou pedir passagem.
I am sorry.|Me desculpe.|Estou pronto.|Estou feliz.|Estou com sono.|Sorry é usado para pedir desculpas.
See you later.|Até mais tarde.|Vi você ontem.|Venha mais tarde.|Estou atrasado.|Later é mais tarde.""")),
("BEGINNER", "Casa e objetos", "🏠", "PICTURE", pics("""
🏠 house uma casa
🚪 door uma porta
🪑 chair uma cadeira
🛏️ bed uma cama
🔑 key uma chave
📖 book um livro
📱 phone um telefone
⏰ clock um relógio
💡 lamp uma lâmpada
☕ cup uma xícara""")),
("BEGINNER", "Presente simples", "🔁", "COMPLETE", rows("""
He ___ coffee every day.|drinks|drink|drinking|to drink|Ele bebe café todo dia.|He, she e it recebem -s.
I ___ in Brazil.|live|lives|living|to live|Eu moro no Brasil.|Com I, o verbo fica sem -s.
She ___ to work by bus.|goes|go|going|gone|Ela vai ao trabalho de ônibus.|Go vira goes na terceira pessoa.
We ___ not eat meat.|do|does|are|is|Nós não comemos carne.|A negação com we usa do not.
___ he speak English?|Does|Do|Is|Are|Ele fala inglês?|Perguntas com he usam does.
My mother ___ dinner at night.|cooks|cook|cooking|to cook|Minha mãe cozinha o jantar à noite.|My mother equivale a she.
They ___ soccer on Sundays.|play|plays|playing|to play|Eles jogam futebol aos domingos.|Com they, sem -s.
The store ___ at nine.|opens|open|opening|to open|A loja abre às nove.|The store equivale a it.
I ___ like noise.|do not|does not|am not|is not|Eu não gosto de barulho.|Com I, a negação é do not.
Where ___ you work?|do|does|are|is|Onde você trabalha?|Perguntas com you usam do.""")),
("INTERMEDIATE", "Na cidade", "🏙️", "PICTURE", pics("""
🚗 car um carro
🚌 bus um ônibus
✈️ airplane um avião
🚲 bicycle uma bicicleta
🚢 ship um navio
🏥 hospital um hospital
🏫 school uma escola
🏦 bank um banco
🌉 bridge uma ponte
🚦 traffic-light um semáforo""")),
("INTERMEDIATE", "Passado simples", "🕰️", "COMPLETE", rows("""
Yesterday I ___ to the beach.|went|go|gone|going|Ontem eu fui à praia.|O passado de go é went.
She ___ a new car last week.|bought|buy|buys|buying|Ela comprou um carro novo na semana passada.|O passado de buy é bought.
We ___ a great movie.|saw|see|seen|seeing|Nós vimos um ótimo filme.|O passado de see é saw.
He ___ not call me.|did|does|do|was|Ele não me ligou.|A negação no passado usa did not.
___ you sleep well?|Did|Do|Were|Are|Você dormiu bem?|Perguntas no passado usam did.
They ___ at home last night.|were|was|are|did|Eles estavam em casa ontem à noite.|Com they, o passado de be é were.
I ___ my keys this morning.|lost|lose|loses|losing|Perdi minhas chaves hoje de manhã.|O passado de lose é lost.
The class ___ at eight.|began|begin|begun|beginning|A aula começou às oito.|O passado de begin é began.
She ___ me a long email.|wrote|write|written|writing|Ela me escreveu um e-mail longo.|O passado de write é wrote.
I was reading when the phone ___.|rang|ring|rings|rung|Eu estava lendo quando o telefone tocou.|Ação pontual no passado.""")),
("INTERMEDIATE", "Expressões do dia", "🗣️", "TRANSLATE", rows("""
Can you give me a hand?|Pode me ajudar?|Pode me dar sua mão?|Pode me aplaudir?|Pode lavar as mãos?|Give a hand é ajudar.
How much is it?|Quanto custa?|Quantos são?|Que horas são?|Como se faz?|How much pergunta o preço.
I am on my way.|Estou a caminho.|Estou no meu caminho errado.|Estou de saída do trabalho.|Estou perdido.|On my way é estar indo.
It does not matter.|Não importa.|Não é matéria.|Não funciona.|Não combina.|Matter aqui é importar.
Take your time.|Sem pressa.|Pegue seu relógio.|Marque um horário.|Seu tempo acabou.|Diz para a pessoa fazer com calma.
Never mind.|Deixa pra lá.|Nunca pense.|Jamais esqueça.|Não tenha medo.|Usado para desistir de um assunto.
I have no idea.|Não faço ideia.|Não tenho ideias novas.|Tive uma ideia.|Não gostei da ideia.|No idea é nenhuma ideia.
Keep in touch.|Mantenha contato.|Não toque.|Guarde isso.|Fique parado.|Keep in touch é manter contato.
It is up to you.|Você decide.|Está acima de você.|É culpa sua.|Levante-se.|Up to you é depender de você.
I will be right back.|Já volto.|Estarei certo.|Vou ficar atrás.|Vou voltar para a direita.|Right back é logo de volta.""")),
("INTERMEDIATE", "Profissões", "🧑‍🍳", "PICTURE", pics("""
🧑‍⚕️ doctor um médico
🧑‍🏫 teacher um professor
🧑‍🍳 chef um chef de cozinha
🧑‍🚒 firefighter um bombeiro
🧑‍🌾 farmer um agricultor
🧑‍✈️ pilot um piloto
🧑‍🎨 artist um artista
🧑‍⚖️ judge um juiz
🧑‍🔧 mechanic um mecânico
🧑‍🚀 astronaut um astronauta""")),
("INTERMEDIATE", "Comparar e contar", "⚖️", "COMPLETE", rows("""
This car is ___ than that one.|faster|fast|fastest|more fast|Este carro é mais rápido que aquele.|Adjetivos curtos usam -er.
She is the ___ student in class.|best|better|good|most good|Ela é a melhor aluna da turma.|O superlativo de good é best.
This book is ___ interesting than the movie.|more|most|much|very|Este livro é mais interessante que o filme.|Adjetivos longos usam more.
There is not ___ milk left.|much|many|few|a|Não sobrou muito leite.|Milk é incontável.
How ___ people are there?|many|much|little|long|Quantas pessoas há?|People é contável.
I have a ___ friends here.|few|little|much|less|Tenho alguns amigos aqui.|A few acompanha contáveis.
Today is ___ than yesterday.|hotter|hot|hottest|more hot|Hoje está mais quente que ontem.|Hot dobra o t.
This is the ___ day of my life.|happiest|happier|happy|most happy|Este é o dia mais feliz da minha vida.|Happy vira happiest.
My house is as big ___ yours.|as|than|like|so|Minha casa é tão grande quanto a sua.|A comparação de igualdade é as ... as.
Her bag is ___ than mine.|heavier|heavy|heaviest|more heavy|A bolsa dela é mais pesada que a minha.|Y vira -ier.""")),
("INTERMEDIATE", "Phrasal verbs", "🧩", "TRANSLATE", rows("""
He gave up smoking.|Ele parou de fumar.|Ele começou a fumar.|Ele ofereceu um cigarro.|Ele continuou fumando.|Give up é desistir ou parar.
We ran out of gas.|Ficamos sem gasolina.|Corremos do gás.|Compramos gasolina.|Saímos correndo.|Run out of é ficar sem.
Please turn off the light.|Por favor, apague a luz.|Por favor, acenda a luz.|Por favor, troque a lâmpada.|Por favor, vire para a luz.|Turn off é desligar.
I am looking for my glasses.|Estou procurando meus óculos.|Estou olhando meus copos.|Estou cuidando dos óculos.|Estou usando óculos.|Look for é procurar.
She takes care of her grandfather.|Ela cuida do avô.|Ela leva o avô.|Ela se parece com o avô.|Ela visita o avô.|Take care of é cuidar.
They put off the game.|Eles adiaram o jogo.|Eles cancelaram o jogo.|Eles venceram o jogo.|Eles saíram do jogo.|Put off é adiar.
Can you pick me up?|Pode me buscar?|Pode me levantar o ânimo?|Pode me escolher?|Pode me ligar?|Pick up é buscar alguém.
I grew up in a small town.|Cresci numa cidade pequena.|Plantei numa cidade pequena.|Mudei para uma cidade pequena.|Conheci uma cidade pequena.|Grow up é crescer.
Find out the price.|Descubra o preço.|Ache a saída.|Pague o preço.|Aumente o preço.|Find out é descobrir.
The plane took off.|O avião decolou.|O avião pousou.|O avião atrasou.|O avião quebrou.|Take off é decolar.""")),
("ADVANCED", "Natureza e ciência", "🔬", "PICTURE", pics("""
🌋 volcano um vulcão
🌪️ tornado um tornado
🌈 rainbow um arco-íris
🔬 microscope um microscópio
🔭 telescope um telescópio
🧲 magnet um ímã
🦉 owl uma coruja
🦋 butterfly uma borboleta
🐢 turtle uma tartaruga
🐙 octopus um polvo""")),
("ADVANCED", "Condicionais", "🔀", "COMPLETE", rows("""
If it rains, we ___ at home.|will stay|stayed|would stay|staying|Se chover, ficaremos em casa.|First conditional usa will.
If I ___ rich, I would travel.|were|am|will be|have been|Se eu fosse rico, eu viajaria.|Second conditional usa were.
If I had studied, I ___ the test.|would have passed|will pass|would pass|had passed|Se eu tivesse estudado, teria passado.|Third conditional usa would have.
If you heat ice, it ___.|melts|melted|would melt|melting|Se você aquece gelo, ele derrete.|Zero conditional usa o presente.
She would help if she ___ time.|had|has|will have|having|Ela ajudaria se tivesse tempo.|A condição usa o passado.
Unless you hurry, you ___ the bus.|will miss|would miss|missed|missing|A menos que se apresse, vai perder o ônibus.|Unless significa a menos que.
If he had left earlier, he ___ late.|would not have been|will not be|is not|was not|Se tivesse saído mais cedo, não teria se atrasado.|Hipótese sobre o passado.
What ___ you do in my place?|would|will|did|are|O que você faria no meu lugar?|Would indica situação imaginária.
If I see her, I ___ her.|will tell|told|would tell|had told|Se eu a vir, vou contar a ela.|Condição provável no futuro.
I wish I ___ more free time.|had|have|will have|am having|Queria ter mais tempo livre.|Wish sobre o presente pede o passado.""")),
("ADVANCED", "Idiomatismos", "🎭", "TRANSLATE", rows("""
Break a leg!|Boa sorte!|Cuidado com a perna!|Vá embora!|Que azar!|Dito antes de apresentações.
It is a piece of cake.|É muito fácil.|É um bolo ruim.|É muito caro.|É uma festa.|Algo muito simples.
He is under the weather.|Ele está indisposto.|Ele está na chuva.|Ele está de férias.|Ele adora o clima.|Sentir-se um pouco doente.
That costs an arm and a leg.|Isso custa uma fortuna.|Isso dói muito.|Isso é muito barato.|Isso exige força.|Muito caro.
Let us call it a day.|Vamos encerrar por hoje.|Vamos marcar um dia.|Vamos ligar durante o dia.|Vamos comemorar a data.|Parar o trabalho do dia.
I am all ears.|Sou todo ouvidos.|Estou com dor de ouvido.|Não ouvi nada.|Ouço tudo errado.|Pronto para escutar.
Once in a blue moon.|Muito raramente.|Uma vez por mês.|Sempre à noite.|Na lua cheia.|Algo que quase nunca acontece.
She spilled the beans.|Ela contou o segredo.|Ela derrubou a comida.|Ela plantou feijão.|Ela fez o jantar.|Revelar um segredo.
Hit the books.|Estudar muito.|Bater nos livros.|Comprar livros.|Publicar um livro.|Começar a estudar.
We are on the same page.|Estamos de acordo.|Lemos a mesma página.|Estamos no mesmo lugar.|Somos do mesmo livro.|Pensar da mesma forma.""")),
("ADVANCED", "Falsos cognatos", "🪤", "TRANSLATE", rows("""
I actually work from home.|Na verdade, trabalho de casa.|Atualmente, trabalho em casa.|Eu gosto de casa.|Eu trabalhava em casa.|Actually é na verdade.
She pretends to be asleep.|Ela finge estar dormindo.|Ela pretende dormir.|Ela precisa dormir.|Ela prefere dormir.|Pretend é fingir.
We eventually agreed.|Acabamos concordando.|Eventualmente discordamos.|Concordamos por acaso.|Concordamos na hora.|Eventually é por fim.
The library is closed.|A biblioteca está fechada.|A livraria está fechada.|A papelaria está fechada.|A gráfica está fechada.|Livraria é bookstore.
Do not push the door.|Não empurre a porta.|Não puxe a porta.|Não bata a porta.|Não tranque a porta.|Push é empurrar.
He is a very sensible man.|Ele é um homem muito sensato.|Ele é um homem muito sensível.|Ele é um homem muito sério.|Ele é um homem muito simples.|Sensible é sensato.
I will attend the meeting.|Vou participar da reunião.|Vou atender a reunião.|Vou cancelar a reunião.|Vou esperar a reunião.|Attend é comparecer.
Her parents are lawyers.|Os pais dela são advogados.|Os parentes dela são advogados.|Os padrinhos dela são advogados.|Os primos dela são advogados.|Parents são os pais.
This fabric is very soft.|Este tecido é muito macio.|Esta fábrica é muito pequena.|Este tecido é muito forte.|Esta fábrica é silenciosa.|Fabric é tecido.
I realized my mistake.|Percebi meu erro.|Realizei meu erro.|Repeti meu erro.|Corrigi meu erro.|Realize é perceber.""")),
("ADVANCED", "Estruturas avançadas", "🏛️", "COMPLETE", rows("""
Hardly ___ I arrived when it started to rain.|had|have|did|was|Mal cheguei, começou a chover.|Há inversão depois de hardly.
Not only ___ late, but he also forgot the keys.|was he|he was|he is|did he be|Ele se atrasou e ainda esqueceu as chaves.|Not only no início pede inversão.
The report ___ by noon tomorrow.|will have been finished|will finish|has finished|is finishing|O relatório estará concluído até o meio-dia de amanhã.|Voz passiva no future perfect.
She suggested that he ___ a doctor.|see|sees|to see|saw to|Ela sugeriu que ele fosse a um médico.|O subjuntivo usa a forma base.
You ___ have seen him; he is abroad.|can't|mustn't|shouldn't|needn't|Você não pode tê-lo visto; ele está no exterior.|Impossibilidade no passado.
___ the rain, we went for a walk.|Despite|Although|However|Because|Apesar da chuva, fomos caminhar.|Despite vem antes de substantivo.
By next year, I ___ here for a decade.|will have worked|will work|have worked|am working|No ano que vem, terei trabalhado aqui por dez anos.|Future perfect.
Rarely ___ such a good speech.|have I heard|I have heard|I heard|did I heard|Raramente ouvi um discurso tão bom.|Advérbio negativo pede inversão.
He denied ___ the window.|breaking|to break|break|broke|Ele negou ter quebrado a janela.|Deny é seguido de -ing.
It is high time we ___ home.|went|go|will go|going|Já passou da hora de irmos para casa.|It is high time pede o passado.""")),
("ADVANCED", "Inglês no trabalho", "💼", "TRANSLATE", rows("""
Let us schedule a meeting.|Vamos marcar uma reunião.|Vamos cancelar uma reunião.|Vamos encerrar a reunião.|Vamos gravar a reunião.|Schedule é agendar.
Please find the file attached.|Segue o arquivo em anexo.|Por favor, procure o arquivo.|Anexe o arquivo, por favor.|O arquivo não foi encontrado.|Fórmula comum em e-mails.
We need to meet the deadline.|Precisamos cumprir o prazo.|Precisamos conhecer o chefe.|Precisamos mudar a linha.|Precisamos marcar o fim.|Meet a deadline é cumprir o prazo.
I will follow up next week.|Retomo o assunto na próxima semana.|Vou seguir você na semana que vem.|Subo de cargo na próxima semana.|Vou acompanhar você até a saída.|Follow up é retomar o contato.
She is in charge of sales.|Ela é responsável pelas vendas.|Ela cobra as vendas.|Ela está fora das vendas.|Ela compra em promoção.|In charge of é responsável por.
Can we postpone the call?|Podemos adiar a ligação?|Podemos antecipar a ligação?|Podemos gravar a ligação?|Podemos encerrar a ligação?|Postpone é adiar.
The company is hiring.|A empresa está contratando.|A empresa está demitindo.|A empresa está fechando.|A empresa está crescendo.|Hire é contratar.
I look forward to your reply.|Aguardo sua resposta.|Olhe para a frente e responda.|Sua resposta está adiantada.|Procuro sua resposta.|Usado no fim de e-mails.
Our profits went up.|Nossos lucros subiram.|Nossas provas subiram.|Nossos preços caíram.|Nossos projetos acabaram.|Profit é lucro.
He asked for a raise.|Ele pediu um aumento.|Ele pediu uma corrida.|Ele levantou a mão.|Ele pediu demissão.|A raise é um aumento de salário.""")),
]
