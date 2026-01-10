public class TesteAnotacao {
    public static void main(String[] args) {
        Class<Tabela> obj = Tabela.class;
        if (obj.isAnnotationPresent(PrimeiraAnotacao.class)) {
       PrimeiraAnotacao anotacao = obj.getAnnotation(PrimeiraAnotacao.class);
        System.out.println(anotacao.value());
        }
    }
}