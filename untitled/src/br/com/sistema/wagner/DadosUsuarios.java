package br.com.sistema.wagner;

import java.util.Scanner;

public class DadosUsuarios {
    public void users() {

        String digiteU;
        String digiteS;
        int tentativas = 3;
        int bloqueio = 3;

        Scanner digiteUsuario = new Scanner(System.in);
        Scanner digiteSenha = new Scanner(System.in);
        Scanner opcoes = new Scanner(System.in);
        Menu menu = new Menu();



        Estrutura wagnerCo = new Estrutura("wagnerCo","02458399");
        Estrutura deividRs = new Estrutura("deividRs","02458398");
        Estrutura henriqueMt = new Estrutura("henriqueMt","02458397");
        Estrutura marceloBl = new Estrutura("marceloBl","02458396");
        Estrutura iveteAv = new Estrutura("iveteAv","02458395");
        Estrutura claudioSi = new Estrutura("claudioSi","02458394");
        Estrutura noemiaOc = new Estrutura("noemiaoC","02458393");




        while (tentativas > 0) {
            System.out.println("digite seu usuario");
            digiteU = digiteUsuario.nextLine();
            if (wagnerCo.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (wagnerCo.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {
                    tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                }  if (bloqueio == 0 ){
                    System.out.println("senha bloqueada acione o administrador");

                }

            } else if (deividRs.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (deividRs.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else { tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                } if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");

                }

            } else if (marceloBl.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (marceloBl.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                } if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");
                }

            } else if (henriqueMt.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (henriqueMt.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                } if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");
                }

            } else if (iveteAv.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (iveteAv.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                } if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");
                }

            } else if (claudioSi.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (claudioSi.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                }if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");
                }

            } else if (noemiaOc.getNome().equalsIgnoreCase(digiteU)) {
                System.out.println("digite a sua senha");
                digiteS = digiteSenha.nextLine();
                if (noemiaOc.getSenha().equalsIgnoreCase(digiteS)) {
                    System.out.println("acesso permitido");
                    menu.sistem1();
                    System.out.println("Favor escolher uma opcao");
                    opcoes.nextInt();
                    break;
                } else {tentativas--;
                    System.out.println("senha invalida");
                    System.out.println("voce tem mais "+ tentativas + " tentantiva(s)");
                    bloqueio--;
                } if (bloqueio == 0){
                    System.out.println("senha bloqueada acione o administrador");
                }

            } else {
                System.out.println("usuario nao cadastrado");
            }

        }
    }
}
