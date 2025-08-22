package org.example;

import java.sql.Connection;
import java.sql.SQLException;

// Visibilidade de pacote
class BaseDAO {

    protected Connection con() throws SQLException {
        return ConnectionFactory.getInstance().get();
    }
}