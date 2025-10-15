public class App {

    public static void main(String[] args) throws Exception {
  


        Curso curso1 = new Curso();
        curso1.setTitulo("Curso: java");
        curso1.setDescricao("Desafio Poo Dio");
        curso1.setCargaHoraria(8);

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso: javaScript");
        curso2.setDescricao("Desafio Poo Dio JavaScript");
        curso2.setCargaHoraria(4);



        mentoria mentoria1 = new Mentoria();
        mentoria1.setTitulo("Mentoria Java");
        mentoria1.setDescricao("Desefio Mentoria");
        mentoria1.setData(LocalDate.now());


        /*System.out.println(curso1);
        System.out.println(curso2);
        System.out.println(mentoria1);*/

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Java Developer");
        bootcamp.setDescricao(" Descricao bootcamp");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria1);

        Dev RodrigoDev = new Dev();
        RodrigoDev.setNome("rodrigo");
        RodrigoDev.inscreverBootCamp(bootcamp);
        System.out.println("Conteudos Inscritos Rodrigo:" + RodrigoDev.getConteudosInscritos());
        RodrigoDev.progredir();
        RodrigoDev.progredir();
        System.out.println("-");
        System.out.println("Conteudos Inscritos rodrigo:" + RodrigoDev.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Rodrigo:" + RodrigoDev.getConteudosConcluidos());
        System.out.println("XP: " + RodrigoDev.calcularTotalXP());
        System.out.println("----------------");

        Dev LeticiaDev = new Dev();
        LeticiaDev.setNome("Leticia");
        LeticiaDev.inscreverBootCamp(bootcamp);
        System.out.println("Conteudos Inscritos Leticia:" + LeticiaDev.getConteudosInscritos());
        LeticiaDev.progredir();
        LeticiaDev.progredir();
        LeticiaDev.progredir();
        System.out.println("-");
        System.out.println("Conteudos Inscritos Leticia:" + LeticiaDev.getConteudosInscritos());
        System.out.println("Conteudos Concluidos Leticia:" + LeticiaDev.getConteudosConcluidos());
        System.out.println("XP: " + LeticiaDev.calcularTotalXP());


    }
}
    
