package controller;

import model.Fornecedor;
import model.Fornecimento;
import model.Produto;

import java.math.BigDecimal;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Control {
    public static void main(String[] args) {

        //1. Faça o que se pede em um único controlador:

        //a. Dado o Instant 1723066578101, em UTC-0, faça o programa imprimir a data e a hora no
        //formato dd/MM/yyyy HH:mm referente a este instante em UTC-0;

        Instant dataLong = Instant.ofEpochMilli(1723066578101L);
        System.out.println("Valor linicial:" + dataLong);
        LocalDateTime dataAjuste = LocalDateTime.ofInstant(dataLong, ZoneId.of("UTC-0"));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataAjuste));


        //b. Dado o mesmo Instant do item “a” faça o programa imprimir a data e a hora no formato
        //dd/MM/yyyy HH:mm referente a este instante em UTC-3, e UTC+1;
        System.out.println("\n");
        System.out.println(dataLong.atZone(ZoneId.of("UTC-3")));
        dataAjuste = LocalDateTime.ofInstant(dataLong, ZoneId.of("UTC-3"));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataAjuste));
        System.out.println(dataLong.atZone(ZoneId.of("UTC+1")));
        dataAjuste = LocalDateTime.ofInstant(dataLong, ZoneId.of("UTC+1"));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataAjuste));


        //c. Dado o mesmo Instant do item “a” faça o programa imprimir a data e a hora no formato
        //dd/MM/yyyy HH:mm referente a este instante em “America/Sao_Paulo”, e “Europe/Paris”.
        //Agora responda (como comentário no código): Existe diferença entre o horário UTC-3 e
        //“America/Sao_Paulo”? E UTC+1 e “Europe/Paris”? Justifique suas respostas.
        System.out.println("\n");
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataLong.atZone(ZoneId.of("America/Sao_Paulo"))));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dataLong.atZone(ZoneId.of("Europe/Paris"))));

        //d. Dada a String “07/08/2024” faça o programa criar uma instância para armazenar esta data,
        //depois, imprima o resultado no formato dd/MM/yyyy;
        System.out.println("\n");
        String dataString = "07/08/2024";
        LocalDate dataformatString = LocalDate.parse(dataString,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy").format(dataformatString));

        //e. Dada a String 14:05 faça o programa criar uma instância para armazenar esta hora, depois,
        //imprima o resultado no formato HH:mm;
        System.out.println("\n");
        String horaString = "14:05";
        LocalTime horaAjustada = LocalTime.parse(horaString,DateTimeFormatter.ofPattern("HH:mm"));
        System.out.println(horaAjustada);




        //f. Data a data 07/09/1822 faça o programa calcular quantos Anos, Meses, e dias se passaram
        //até o dia de hoje. Imprima o resultado;
        System.out.println("\n");
        String dataInicioString = "07/09/1822";
        LocalDate dataInicio = LocalDate.parse(dataInicioString,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        LocalDate hoje = LocalDate.now();
        Period periodo = Period.between(dataInicio,hoje);
        System.out.println(periodo);

        //g. Dado o timestamp 2024-08-07T21:50:41Z de início de execução de um algoritmo e o
        //timestamp 2024-08-07T21:50:44Z de fim de execução do mesmo algoritmo, faça o
        //programa calcular o tempo que o algoritmo levou em execução (resultado = 3s);
        System.out.println("\n");
        Instant inicio = Instant.parse("2024-08-07T21:50:41Z");
        Instant fim = Instant.parse("2024-08-07T21:50:44Z");
        Duration duracao = Duration.between(inicio,fim);
        System.out.println(duracao.getSeconds() + " segundos");


        //h. O front-end de uma aplicação enviou a seguinte data e hora para ser armazena no back-end
        //“12/06/2014 17:00” (uma String). Com base nesse dado, faça o programa armazena esta
        //data e hora e imprima o resultado no formato dd/MM/yyyy HH:mm;
        System.out.println("\n");
        String dateFront = "12/06/2014 17:00";
        LocalDateTime dateFrontN = LocalDateTime.parse(dateFront,DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        System.out.println(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm").format(dateFrontN));

        //i. Para o diagrama Produto-Fornecedor-Fornecimento (para todos os fornecimentos considere
        //o preço de custo de cada produto R$ 10,00 e a quantidade fornecida 100 unidades, o estoque
        //de produto inicial 0, e um único produto de um mesmo fornecedor.):

        Fornecedor For1 = new Fornecedor(123456L,"dada","eadead","fawef","1323",null);
        Produto Danone = new Produto("awdawd","Danone","Danonao grosso",0, BigDecimal.valueOf(10.0),BigDecimal.valueOf(15.0), List.of(For1));

        //a. Faça o programa registrar um fornecimento com a data de hoje. Imprima o
        //resultado;
        System.out.println("\n");
        Fornecimento f1 = new Fornecimento(LocalDateTime.now(),100,Danone.getPrecoDeCusto().multiply(BigDecimal.valueOf(100.0)),For1,Danone);
        System.out.println("Fornecimento data now: " + f1);

        //b. Faça o programa registrar um fornecimento com a data de 30 dias atrás. Imprima
        //o resultado;
        System.out.println("\n");
        Fornecimento f2 = new Fornecimento(LocalDateTime.now().minusDays(30L),100,Danone.getPrecoDeCusto().multiply(BigDecimal.valueOf(100.0)),For1,Danone);
        System.out.println("Fornecimento data 30 dias antes: " + f2);

        //c. Faça o programa registrar um fornecimento com a data de 60 dias atrás. Imprima
        //o resultado;
        System.out.println("\n");
        Fornecimento f3 = new Fornecimento(LocalDateTime.now().minusDays(60L),100,Danone.getPrecoDeCusto().multiply(BigDecimal.valueOf(100.0)),For1,Danone);
        System.out.println("Fornecimento data 60 dias antes: " + f3);

        List<Fornecimento> fornecimentos = new ArrayList<>();
        fornecimentos.add(f1);
        fornecimentos.add(f2);
        fornecimentos.add(f3);

        //d. Agora faça o programa imprimir um relatório com os fornecimentos detalhados
        //dos últimos 30 dias, bem como, o total desses fornecimentos;

        System.out.println("\n");
        BigDecimal cont = BigDecimal.ZERO;

        for(Fornecimento fornecimento : fornecimentos){
            if (fornecimento.getData().isAfter(LocalDateTime.now().minusDays(31L))){
                System.out.print(fornecimento);
                cont = cont.add(fornecimento.getValorTotal());
            }
        }
        System.out.println("\nValor total dos fornecimetos de 30 dias: " + cont);

        //e. Agora faça o programa imprimir um relatório com os fornecimentos detalhados
        //dos últimos 60 dias, bem como, o total desses fornecimentos;

        System.out.println("\n");
        cont = BigDecimal.ZERO;

        for(Fornecimento fornecimento : fornecimentos){
            if (fornecimento.getData().isAfter(LocalDateTime.now().minusDays(61L))){
                System.out.print(fornecimento);
                cont = cont.add(fornecimento.getValorTotal());
            }
        }
        System.out.println("\nValor total dos fornecimetos de 60 dias: " + cont);





    }
}
