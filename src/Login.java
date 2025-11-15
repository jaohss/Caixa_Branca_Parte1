import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
//João Henrique Santos da Silva

public class Login {
    public Connection conectarBD(){
        Connection conn = null; //1
        try { //2
            Class.forName("com.mysql.Driver.Manager").newInstance(); //3 (Carrega o driver do MySQL)
            String url = "jdbc:mysql://127.0.0.1/test?user=lopes&password=123"; //4 (Define a variável da URL para a conexão com o BD)
            conn = DriverManager.getConnection(url); //5 (Tenta estabelecer conexão com o BD)
        } catch (Exception e) {} //6 - Entra no bloco de catch caso ocorra erro no try
    return conn; } //7 - Retorna o método conectarBD()

    public String nome=""; //8 - Declaração de uma variável String que define o nome como nulo
    public boolean result = false; //9 - Declaração de uma variável booleana que define o resultado inicial como falso

    public boolean verificarUsuario(String login, String senha){ //10 - Entrada no método verificarUsuario.
        String sql = ""; //11 - Declaração da variável String sql, para ser utilizada para a instrução de SQL
        Connection conn = conectarBD(); //12 - Chama o método conectarBD(), para que haja a conexão com o BD
        //INSTRUÇÃO SQL
        //*13 - (Montagem do início da instrução SQL; Acrescenta condição SQL do login; Acrescenta condição SQL da senha) */
        sql += "select nome from usuarios ";
        sql += "where login = " + "'" + login + "'";
        sql += " and senha = " + "'" + senha + "'";
        try {//14 - Entra no bloco Try do método verificarUsuario()
            Statement st = conn.createStatement(); //15 - Define e cria o objeto Statement
            ResultSet rs = st.executeQuery(sql);//16 - Define objeto de consulta ResultSet para consulta SQL
            if(rs.next()){//17 - Avalia se a condição é true ou false
                result = true;
                nome = rs.getString("nome");}
        } catch (Exception e) {}//18 - Entra no bloco cath caso ocorra erro no try do método verificarUsuario()
    return result;}//19 - Retorna o resultado final do método verificarUsuario()
}
