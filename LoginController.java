package biblioteca.java;

public class LoginController {
public String realizarLogin(String user, String pass) {
	//Simulação de banco de dados
	if(user.equals("admin") && pass.equals("123")) {
		return "Home";
	}else {
		return "Erro";
		}
}
}