package com.fx.properties;

import com.fx.entity.BankAccount;
import com.fx.entity.UserAccount;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class HibernateProperties {

    @Autowired
    public HibernateConfigurationProperties properties;

    @Bean
    public SessionFactory sessionFactory(){
        var config = new Configuration();
        config
            .addAnnotatedClasses(BankAccount.class, UserAccount.class)
            .setProperty("hibernate.connection.driver_class", "org.postgresql.Driver")
            .setProperty("hibernate.connection.url", properties.getUrl())
            .setProperty("hibernate.connection.username", properties.getUserName())
            .setProperty("hibernate.connection.password", properties.getPassword())
            .setProperty("hibernate.show_sql", "true")
            .setProperty("hibernate.hbm2ddl.auto", "create-drop");

        return config.buildSessionFactory();
    }
}
