package com.rnum.app.activation.number.variable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SelfIncrementingService {
	
	@Autowired
	private DataSource dataSource;
	
	public int selfIncrementingService(String bookshopService) {
        try (Connection conn = dataSource.getConnection()) {
            PreparedStatement update = conn.prepareStatement(
                "UPDATE cat_variables_mig SET cont = cont + 1 WHERE lib = ?");
            update.setString(1, bookshopService);
            update.executeUpdate();

            PreparedStatement select = conn.prepareStatement(
                "SELECT cont FROM cat_variables_mig WHERE lib = ?");
            select.setString(1, bookshopService);
            ResultSet rs = select.executeQuery();

            if (rs.next()) {
                return rs.getInt("cont");
            } else {
                throw new RuntimeException("Variable with lib not found: " + bookshopService);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error when incrementing counter", e);
        }
	}
}