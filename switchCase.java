public class switchCase {
    public static void main(String[] args){
        int nota;

        java.util.Scanner 
        Scanner = new java.util.Scanner(System.in);

        System.out.print("Digite a nota: ");
        nota = Scanner.nextInt();

        switch (nota) {
            case 10:
                System.out.println("Parabéns");
                System.out.print("Conceito A");
                break;
            case 9:
                System.out.print("Canceito A");
                break;
            case 8:
                System.out.print("Conceito B");
                break;
            case 7:
                System.out.print("Conceito C");
                break;
            default:
                System.out.print("Reprovado");
                break;
        }
    }
}
