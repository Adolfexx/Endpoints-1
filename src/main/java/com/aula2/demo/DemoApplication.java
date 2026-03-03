package com.aula2.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
@RestController
public class DemoApplication {
    @GetMapping("/saudacao/{nome}")
    public String mensagemSaudacao(@PathVariable String nome) {
        return "Ola, " + nome + "! Bem-vinda ao Spring Boot!";
    }

    @GetMapping("/soma/{numero1}/{numero2}")
    public String mensagemSoma(@PathVariable int numero1, @PathVariable int numero2) {
        int resultado = numero1 + numero2;
        return "total deu:" + resultado;
    }

    @GetMapping("/info")
    public String informações() {
        String java = System.getProperty("java.version");

        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String data = agora.format(formato);

        return "nome atividade 1, versão :" + java + "data e hora:" + data + ", esta funcionando";
    }

    @GetMapping("/primo/{numero}")
    public String verificarPrimo(@PathVariable int numero) {
        if (numero <= 1) {
            return "o número " + numero + " não é primo";
        }

        boolean ePrimo = true;
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                ePrimo = false;
                break;
            }
        }

        if (ePrimo) {
            return " número " + numero + " ptimo";
        } else {
            return " número " + numero + " não é primo";
        }
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


}
//@springbootapplication -> ele é pra ativar o processo, ele vai falar pro java que é uma aplicação spring
//então temos que usar ele antes de começar o processo do spring, ele vai ativar a configuração
//vai procurar os outros componentes, como o @restcontroller e definar esta classe como principal

//restcontroller ->> ele vai transformar minha classe tipo em uma atendende de balcão, sem ela
// o spring não sabe ouvir as chamadas vindo da internet

// o termo rest antes é o que indica que vamos usar texto, json

//quando escrevi o @getmappgin..... eu criei um endpoint
// o getmapping vai defirnir um get ( quando alguem tenta ler algo no navegador)

// o /saudacao/{nmome} é o endereço, o {nome} é umma variavel de caminha, vai ser o dado que o úsuario
// vai ddigitar

// no @pathvaariable ela vai pegar o valor que o usuario digitou na url,  e vai colocar na string nome
// dando o return


//Math.sqrt calcula a raiz quadrada