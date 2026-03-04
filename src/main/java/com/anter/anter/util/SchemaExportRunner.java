package com.anter.anter.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.hibernate.jpa.HibernatePersistenceProvider;
import org.hibernate.tool.schema.TargetType;
import org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

//@Component
//public class SchemaExportRunner implements CommandLineRunner {
//    @Override
//    public void run(String... args) {
//        System.out.println("🛠 Generating schema to V1__init.sql...");
//        Persistence.createEntityManagerFactory("default").close();
//        System.out.println("✅ Done: V1__init.sql generated.");
//    }
//}