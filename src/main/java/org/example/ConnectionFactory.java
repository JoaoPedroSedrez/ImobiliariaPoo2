package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Visibilidade de pacote
class ConnectionFactory {

    // Atributo global / estático
    private static ConnectionFactory instance;

    // Construtor privado
    private ConnectionFactory() {
    }

    public static ConnectionFactory getInstance() {
        if (instance == null)
            instance = new ConnectionFactory();
        return instance;
    }

    // Criação da conexão com o banco de dados
    public Connection get() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/imobiliaria?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
        String usuario = "root";        // seu usuário MySQL
        String senha = "jps291105";    // sua senha MySQL

        return DriverManager.getConnection(url, usuario, senha);
    }
}