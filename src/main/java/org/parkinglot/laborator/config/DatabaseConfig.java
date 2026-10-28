package org.parkinglot.laborator.config;

import jakarta.annotation.sql.DataSourceDefinition;

@DataSourceDefinition(
        name = "java:app/jdbc/ParkingLot",
        className = "com.mysql.cj.jdbc.MysqlDataSource",
        url = "jdbc:mysql://localhost:3306/ParkingLot",
        user = "ParkingLotUser",
        password = "12345",
        properties = {
                "useSSL=false",
                "allowPublicKeyRetrieval=true"
        }
)
public class DatabaseConfig {
}
