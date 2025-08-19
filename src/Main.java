import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       String cep = "99482-000";
//       cep = "A98855899578A";

       String cepLimpo = cep.replaceAll("[^0-9]","");

       if(cepLimpo.matches("\\d{8}")){
//     if(Pattern.matches("\\d{8}", cepLimpo)){
               System.out.println("Cep " + cepLimpo + " é válido");
       }
       else {
               System.out.println("Cep " + cepLimpo + " não é válido");
       }

       String email = "email@email.com.br";

       Boolean emailVerificado =
               Pattern.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", email);

        System.out.println(emailVerificado);
    }
}