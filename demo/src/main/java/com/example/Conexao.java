package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Conexao{
	public static Connection conn;

	public static Connection getConnection(){
		try{
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/banco","root","root");
			System.out.println(conn);
			System.out.println("Conexão realizada com sucesso");
		}catch(Exception e){
			e.printStackTrace();
		}
		return conn;
	}

	public static void create(){
		try{
			PreparedStatement stmt = conn.prepareStatement("INSERT INTO usuarios(nome,telefone) VALUES(?,?)");
			stmt.setString(1,"Gabriel Coutinho");
			stmt.setString(2,"119456548");
            stmt.executeUpdate();
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}

