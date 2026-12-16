// pessola bem-vindos a mais um video meu espero que seu dia esteja sendo abençoado po Deus miseicordioso! Espero que nõ esteja triste, ansioso, depressivo se quiser comentar e compartilhar seu dia, digite ai em baixo ou do seu lado, como foi seu dia, ou como está sendo sua vida ultimamente, para convesarmos enquanto voce meu querido e minha querida assite codigos rodando na tela ok? Fique tranquilo ou tranquila, sem julgamentos, decisões são decisões cabe você encarar o erro do dia como aprendizado e não sermão, se voce sente que você está certo entao voce está certo, analisou pesquisou tudo bonito entao pronto, fuqie trnquila(o) de consiencia limp, não foi culpa sua, Deus viu! Amem!

// vamos primeiro documentar a introdução!

// agora que temos a introdução vamos para a arquitetura de projeto!

import java.util.ArrayList;
import java.time.LocalTime;
import java.util.Scanner;

class uma {
    String nome;
    String email;
    String senha;

    public uma() {};

    public uma(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
}

class duas {
    String produto;
    int id;
    String preco;

    public duas() {};

    public duas(String produto, int id, String preco) {
        this.produto = produto;
        this.id = id;
        this.preco = preco;
    }
} //André Costa da Silvinha

public class usuarioFinal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("| BANCO DE DADOS |");
        ArrayList<String> d1 = new ArrayList<>();
        ArrayList<String> d2 = new ArrayList<>();
        ArrayList<String> d3 = new ArrayList<>();
        ArrayList<String> d4 = new ArrayList<>();
        ArrayList<String> d5 = new ArrayList<>();
        ArrayList<String> d6 = new ArrayList<>();
        //========================================================================
// <-- OBS: salvo e acordo com que usuario digitou ! Se o usuario não se lembra, devera criar uma nova conta
        d1.add("Andre Costa da Silva"); 
        d1.add("Kevin costa De caprio");
        d1.add("Lurde Mendes Souza de Almeida");
        d1.add("Eduardo Viera da Silva Santana");

        //========================================================================

        d2.add("andrecssilva@hotmail.com");
        d2.add("kevinhoquentin@gmail.com");
        d2.add("eduzinhovivi@Outlook.com.br");
        d2.add("joserocha@gmail.com");

        //========================================================================

        d3.add("[CRIPTOGRAFIELD[*******************]1]");
        d3.add("[CRIPTOGRAFIELD[*******************]2]");
        d3.add("[CRIPTOGRAFIELD[*******************]3]");
        d3.add("[CRIPTOGRAFIELD[*******************]4]");

        //========================================================================

        d4.add("| PRL1: [PLAYSTATION_5] | ID; ([id_938375]) - [1] |");
        d4.add("| PRL2: [ASPIRADOR_EM_PÓ (APOCLISE)] | ID; ([id_128474]) - [2] |");
        d4.add("| PRL3: [IPHONE13_PRO_MAX] | ID; ([id_037670]) - [3] |");
        d4.add("| PRL4: [IPOD_14 - (FINTECHNOLYES)] | ID; ([id_197823]) - [4] |");

        //========================================================================

        d5.add("| PRL1: R$ 3.500,00 ");
        d5.add("| PRL1: R$ 260,77 ");
        d5.add("| PRL1: R$ 2.400,00 ");
        d5.add("| PRL1: R$ 2.900,99 ");

        //========================================================================

        d6.add("| PRL1: HS | 15:24 | DTR: 12/12/2026");
        d6.add("| PRL2: HS | 19:30 | DTR: 08/12/2026");
        d6.add("| PRL3: HS | 10:12 | DTR: 10/12/2026");
        d6.add("| PRL4: HS | 09:56 | DTR: 20/12/2026");

        //================================FIM=====================================

        System.out.println("|=============================================|");
        System.out.println("| DIGITE SEUS DADOS PARA RASTREAR SEU PRODUTO |");
        System.out.println("|=============================================|");

        System.out.print("SEU NOME: ");
        String username = sc.nextLine();

        if(username.equals("Andre Costa da Silva")) {
            System.out.println("| CORRETO ! VERIFIQUE SEU NOME DE EMAIL POR FAVOR! | "); //DESCULPA ESCREVI ERRADO PELO MOR DE DEUS!!!
        }
        else if(username.equals("Kevin costa De caprio")) {
            System.out.println("| CORRETO ! VERIFIQUE SEU NOME DE EMAIL POR FAVOR! | ");
        }
        else if(username.equals("Lurde Mendes Souza de Almeida")) {
            System.out.println("| CORRETO ! VERIFIQUE SEU NOME DE EMAIL POR FAVOR! | ");
        }
        else if(username.equals("Eduardo Viera da Silva Santana")) {
            System.out.println("| CORRETO ! VERIFIQUE SEU NOME DE EMAIL POR FAVOR! | ");
        }
        else {
            System.out.println("| INCORRETO ! VERIFIQUE SEU NOME E TENTE NOVAMENTE POR FAVOR ! | ");
        }

        System.out.print("DIGITE SEU EMAIL: (Ex: email1@gmail.com) ");
        String endereco_email = sc.nextLine();

        if(endereco_email.equals("andrecssilva@hotmail.com")) {
            System.out.println("| CORRETO ! VERIFIQUE SUA SENHA ABAIXO POR FAVOR! | ");
        }
        else if(endereco_email.equals("kevinhoquentin@gmail.com")) {
            System.out.println("| CORRETO ! VERIFIQUE SUA SENHA ABAIXO POR FAVOR! | ");
        }
        else if(endereco_email.equals("eduzinhovivi@Outlook.com.br")) {
            System.out.println("| CORRETO ! VERIFIQUE SUA SENHA ABAIXO POR FAVOR! | ");
        }
        else if(endereco_email.equals("joserocha@gmail.com")) {
            System.out.println("| CORRETO ! VERIFIQUE SUA SENHA ABAIXO POR FAVOR! | ");
        }
        else {
            System.out.println("| INCORRETO ! VERIFIQUE SEU EMAIL E TENTE NOVAMENTE POR FAVOR ! | ");
        }

        System.out.print("DIGITE SUA SENHA: ");
        String pass = sc.nextLine();

        if(pass.equals("[CRIPTOGRAFIELD[*******************]1]")) {
            System.out.println("| CORRETO ! AGUARDO DE SISTEMA PARA VER SUA ENTREGA.... | ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else if(pass.equals("[CRIPTOGRAFIELD[*******************]2]")) {
            System.out.println("| CORRETO ! AGUARDO DE SISTEMA PARA VER SUA ENTREGA.... | ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else if(pass.equals("[CRIPTOGRAFIELD[*******************]3]")) {
            System.out.println("| CORRETO ! AGUARDO DE SISTEMA PARA VER SUA ENTREGA.... | ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else if(pass.equals("[CRIPTOGRAFIELD[*******************]4]")) {
            System.out.println("| CORRETO ! AGUARDO DE SISTEMA PARA VER SUA ENTREGA.... | ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else {
            System.out.println("| INCORRETO ! VERIFIQUE SUA SENHA E TENTE NOVAMENTE POR FAVOR ! | ");
        }

        uma um = new uma(username, endereco_email, pass);

        System.out.print("ESQUECEU A SENHA? ");
        String s_n = sc.nextLine();

        String novaSenha1 = "";
        String novaSenha2 = "";
        String novaSenha3 = "";
        String novaSenha4 = "";

        if(s_n.equals("sim")) {
            System.out.print("SEU EMAIL: ");
            String novoEmail = sc.nextLine();
            if(novoEmail.equals("andrecssilva@hotmail.com")) {
                System.out.println("| CORRETO ! ENVIAMOS UM TOKEN DE VERIFICAÇÃO DE ACESSO PARA ESTE EMAIL" + novoEmail + " | DIGITE ABAIXO POR FAVOR ! ");
                System.out.print("TOKEN: ");
                String token1 = sc.nextLine();
                if(token1.equals("45*(9)") || token1.equals("09¨$%")) {
                    System.out.print("DIGITE A NOVA SENHA: ");
                    novaSenha1 = sc.nextLine();
                    d3.remove("[CRIPTOGRAFIELD[*******************]1]");
                    d3.add(0, novaSenha1);
                    System.out.println(d3);
                    System.out.print("DIGITE A NOVA SENHA: ");
                    String NS1 = sc.nextLine();
                    if(NS1.equals(novaSenha1)) {
                        System.out.println(" CORRETO ! ");
                    }
                    else {
                        System.out.println("SENHA INCORRETA ! TENTE NOVAMENTE MAIS TARDE ! ");
                        return;
                    }
                }
                else {
                    System.out.println("TOKEN INCORRETO ! TENTE NOVAMENTE MAIS TARDE ! ");
                }
            }    
            else if(novoEmail.equals("kevinhoquentin@gmail.com")) {
                System.out.println("| CORRETO ! ENVIAMOS UM TOKEN DE VERIFICAÇÃO DE ACESSO PARA ESTE EMAIL" + novoEmail + " | DIGITE ABAIXO POR FAVOR ! ");
                System.out.print("TOKEN: ");
                String token2 = sc.nextLine();
                if(token2.equals("8202") || token2.equals("0928(65*")) {
                    System.out.print("DIGITE A NOVA SENHA: ");
                    novaSenha2 = sc.nextLine();
                    d3.remove("[CRIPTOGRAFIELD[*******************]2]");
                    d3.add(1, novaSenha2);
                    System.out.println(d3);
                    System.out.print("DIGITE A NOVA SENHA: ");
                    String NS2 = sc.nextLine();
                    if(NS2.equals(novaSenha2)) {
                        System.out.println(" CORRETO ! ");
                    }
                    else {
                        System.out.println("SENHA INCORRETA ! TENTE NOVAMENTE MAIS TARDE ! ");
                        return;
                    }
                }
                else {
                    System.out.println("TOKEN INCORRETO ! TENTE NOVAMENTE MAIS TARDE ! ");
                }
            }
            else if(novoEmail.equals("eduzinhovivi@Outlook.com.br")) {
                System.out.println("| CORRETO ! ENVIAMOS UM TOKEN DE VERIFICAÇÃO DE ACESSO PARA ESTE EMAIL" + novoEmail + " | DIGITE ABAIXO POR FAVOR ! ");
                System.out.print("TOKEN: ");
                String token3 = sc.nextLine();
                if(token3.equals("2026@") || token3.equals("78*54")) {
                    System.out.print("DIGITE A NOVA SENHA: ");
                    novaSenha3 = sc.nextLine();
                    d3.remove("[CRIPTOGRAFIELD[*******************]3]");
                    d3.add(2, novaSenha3);
                    System.out.println(d3);
                    System.out.print("DIGITE A NOVA SENHA: ");
                    String NS3 = sc.nextLine();
                    if(NS3.equals(novaSenha3)) {
                        System.out.println(" CORRETO ! ");
                    }
                    else {
                        System.out.println("SENHA INCORRETA ! TENTE NOVAMENTE MAIS TARDE ! ");
                        return;
                    }
                }
                else {
                    System.out.println("TOKEN INCORRETO ! TENTE NOVAMENTE MAIS TARDE ! ");
                }
            }
            else if(novoEmail.equals("joserocha@gmail.com")) {
                System.out.println("| CORRETO ! ENVIAMOS UM TOKEN DE VERIFICAÇÃO DE ACESSO PARA ESTE EMAIL" + novoEmail + " | DIGITE ABAIXO POR FAVOR ! ");
                System.out.print("TOKEN: ");
                String token4 = sc.nextLine();
                if(token4.equals("0002¨%") || token4.equals("5069")) {
                    System.out.print("DIGITE A NOVA SENHA: ");
                    novaSenha4 = sc.nextLine();
                    d3.remove("[CRIPTOGRAFIELD[*******************]4]");
                    d3.add(3, novaSenha4);
                    System.out.println(d3);
                    System.out.print("DIGITE A NOVA SENHA: ");
                    String NS4 = sc.nextLine();
                    if(NS4.equals(novaSenha4)) {
                        System.out.println(" CORRETO ! ");
                    }
                    else {
                        System.out.println("SENHA INCORRETA ! TENTE NOVAMENTE MAIS TARDE ! ");
                        return;
                    }
                }
                else {
                    System.out.println("TOKEN INCORRETO ! TENTE NOVAMENTE MAIS TARDE ! ");
                }
            
            }
            else {
                System.out.println("EMAIL INCORRETO ! VERIFIQUE O EMAIL CORRETAMENTE E TENTE NOVAMENTE ! ");
            }
        }    
        else if(s_n.equals("nao")) {
            System.out.println("SENHA INCORRETA ! TENTE NOVAMENTE MAIS TARDE ! ");
        }
        else {
            System.out.println("ERRO: supportTechNapoliSolutions@gmail.com ");
            return;
        }

        System.out.println("|_|==============================================================|_|");
        System.out.println("|_|   ESCOLHA AS OPÇÕES ABAIXO PARA RASTREARMOS O SEU PEDIDO !   |_|");
        System.out.println("|_|==============================================================|_|");

        System.out.print("QUAL O NOME DO SEU PRODUTO? ");
        String prl = sc.nextLine();

        if(prl.equals("PLASTATION 5")) {
            System.out.println("CORRETO ! ");
        }
        else if(prl.equals("ASPIRADOR EM PÓ")) {
            System.out.println("CORRETO ! ");
        }
        else if(prl.equals("IPHONE 13 PRO MAX")) {
            System.out.println("CORRETO ! ");
        }
        else if(prl.equals("IPOD 14")) {
            System.out.println("CORRETO ! ");
        }
        else {
            System.out.println(" | NOME DE PRODUTO INVALIDO ! TENTE NOVAMENTE ! | ");
        }

        System.out.println("===================================");
        System.out.println("           DADOS SALVOS !          ");
        System.out.println("===================================");

        System.out.print("ID DO PRODUTO: ");
        int ids = sc.nextInt();
        sc.nextLine();

        if(ids == 938375) {
            System.out.println(" CORRETO ! VEJA O PREÇO POR FAVOR ! ");
        }
        else if(ids == 128474) {
            System.out.println(" CORRETO ! VEJA O PREÇO POR FAVOR ! "); // <-- numeros inteiros nao começam e não pode ter 0  kkkkk esqueci kkkkk
        }
        else if(ids == 037670) {
            System.out.println(" CORRETO ! VEJA O PREÇO POR FAVOR ! ");
        }
        else if(ids == 197823) {
            System.out.println(" CORRETO ! VEJA O PREÇO POR FAVOR ! ");
        }
        else {
            System.out.println("ID INCORRETO ! POR FAVOR, TENTE NOVAMENTE MAIS TARDE ! ");
        }

        System.out.print("PREÇO DO SEU PRODUTO: ");
        String pre = sc.nextLine();

        if(pre.equals("R$ 3.500,00")) {
            System.out.println(" CORRETO ! AGUARDE UM INSTANTE POR FAVOR ! ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
            
        }
        else if(pre.equals("R$ 260,77")) {
            System.out.println(" CORRETO ! AGUARDE UM INSTANTE POR FAVOR ! ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else if(pre.equals("R$ 2.400,00")) {
            System.out.println(" CORRETO ! AGUARDE UM INSTANTE POR FAVOR ! ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else if(pre.equals("R$ 2.900,99")) {
            System.out.println(" CORRETO ! AGUARDE UM INSTANTE POR FAVOR ! ");
            System.out.println("| CHECK-DRIVES.... [OK]-[1]");
            System.out.println("| CHECK-DRIVES.... [OK]-[2]");
            System.out.println("| CHECK-DRIVES.... [OK]-[3]");
            System.out.println("| CHECK-DRIVES.... [OK]-[4]");
            System.out.println("| SUCESSFULL! |");
        }
        else {
            System.out.println("PREÇO INFORMADO INCORRETO ! DIGITE NOVAMENTE OU TENTE MAIS TARDE ! ");
        }

        System.out.println("===========================================================================");
        System.out.println("        DADOS SALVOS E BEM ANALISDADOS! OBRIGADO PELA SUA PACIENCIA!       ");
        System.out.println(" NOS INFORME ALGUNS DADOS COMPLEMETARES DE SEU PRODUTO PARA VERIFICARMOS ! ");
        System.out.println("===========================================================================");

        duas du = new duas(prl, ids, pre);

        LocalTime hs = LocalTime.now();

        System.out.print("QUAL O HORARIO DA SUA ENTREGA CLIENTE " + um.nome + " ? ");
        LocalTime horario = LocalTime.parse(sc.nextLine());

        System.out.print("QUAL A DATA DE SUA ENTREGA? ");
        String DTR = sc.nextLine();

        if(horario.isAfter(hs)) {
            System.out.println("[ ATRASADO ! ]");
        }
        else {
            System.out.println("[ NO PRAZO ! ]");
        }

        if(DTR.equals("12/12/2026")) {
            System.out.println("===================================");
            System.out.println("          RELATORIO FINAL          ");
            System.out.println("| NOME: " + um.nome + " | EMAIL: " + um.email + " | SENHA: " + um.senha + "NOVA SENHA: " + novaSenha1 + " | ");
            System.out.println("| PRODUTO: " + du.produto + " | ID DO PRODUTO: " + du.id + " | PREÇO: " + du.preco  + " | ");
            System.out.println("===================================");
            System.out.println("        HORARIO DA ENTREGA:        ");
            System.out.println("===================================");
            int hora1 = horario.getHour();
            int minutos1 = horario.getMinute();
            int segundos1 = horario.getSecond();
            System.out.println(" | HORARIO DA ENTREGA: | ");
            System.out.println(" | HORA: " + hora1 + " | ");
            System.out.println(" | MINUTOS: " + minutos1 + " | ");
            System.out.println(" | SEGUNDOS: " + segundos1 + " | ");
            System.out.println("===================================");
        }
        else if(DTR.equals("08/12/2026")) {
            System.out.println("===================================");
            System.out.println("          RELATORIO FINAL          ");
            System.out.println("| NOME: " + um.nome + " | EMAIL: " + um.email + " | SENHA: " + um.senha + "NOVA SENHA: " + novaSenha2 + " | ");
            System.out.println("| PRODUTO: " + du.produto + " | ID DO PRODUTO: " + du.id + " | PREÇO: " + du.preco  + " | ");
            System.out.println("===================================");
            System.out.println("        HORARIO DA ENTREGA:        ");
            System.out.println("===================================");
            int hora2 = horario.getHour();
            int minutos2 = horario.getMinute();
            int segundos2 = horario.getSecond();
            System.out.println(" | HORARIO DA ENTREGA: | ");
            System.out.println(" | HORA: " + hora2 + " | ");
            System.out.println(" | MINUTOS: " + minutos2 + " | ");
            System.out.println(" | SEGUNDOS: " + segundos2 + " | ");
            System.out.println("===================================");
        }
        else if(DTR.equals("10/12/2026")) {
            System.out.println("===================================");
            System.out.println("          RELATORIO FINAL          ");
            System.out.println("| NOME: " + um.nome + " | EMAIL: " + um.email + " | SENHA: " + um.senha + "NOVA SENHA: " + novaSenha3 + " | ");
            System.out.println("| PRODUTO: " + du.produto + " | ID DO PRODUTO: " + du.id + " | PREÇO: " + du.preco  + " | ");
            System.out.println("===================================");
            System.out.println("        HORARIO DA ENTREGA:        ");
            System.out.println("===================================");
            int hora3 = horario.getHour();
            int minutos3 = horario.getMinute();
            int segundos3 = horario.getSecond();
            System.out.println(" | HORARIO DA ENTREGA: | ");
            System.out.println(" | HORA: " + hora3 + " | ");
            System.out.println(" | MINUTOS: " + minutos3 + " | ");
            System.out.println(" | SEGUNDOS: " + segundos3 + " | ");
            System.out.println("===================================");
        }
        else if(DTR.equals("20/12/2026")) {
            System.out.println("===================================");
            System.out.println("          RELATORIO FINAL          ");
            System.out.println("| NOME: " + um.nome + " | EMAIL: " + um.email + " | SENHA: " + um.senha + "NOVA SENHA: " + novaSenha4 + " | ");
            System.out.println("| PRODUTO: " + du.produto + " | ID DO PRODUTO: " + du.id + " | PREÇO: " + du.preco  + " | ");
            System.out.println("===================================");
            System.out.println("        HORARIO DA ENTREGA:        ");
            System.out.println("===================================");
            int hora4 = horario.getHour();
            int minutos4 = horario.getMinute();
            int segundos4 = horario.getSecond();
            System.out.println(" | HORARIO DA ENTREGA: | ");
            System.out.println(" | HORA: " + hora4 + " | ");
            System.out.println(" | MINUTOS: " + minutos4 + " | ");
            System.out.println(" | SEGUNDOS: " + segundos4 + " | ");
            System.out.println("===================================");
        }
        else {
            System.out.println(" TENTE NOVAMENTE ! ");
        }

        System.out.println(" OBRIGADO POR CONTAR COM MERCADO LIVRE ! VOLTE SEMPRE CLIENTE " + um.nome + " !! ");
    }
}