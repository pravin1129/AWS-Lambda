package com.pravin.jms.config;

import jakarta.jms.ConnectionFactory;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.connection.JmsTransactionManager;

@Configuration
public class JmsConfig {

    @Bean
    public ConnectionFactory connectionFactory(
            SecretsManagerConfig.MqCredentials credentials) {

        String brokerUrl = System.getenv("MQ_BROKER_URL");

        if (brokerUrl == null || brokerUrl.isBlank()) {
            throw new IllegalStateException(
                    "MQ_BROKER_URL environment variable is not configured"
            );
        }

        ActiveMQConnectionFactory factory =
                new ActiveMQConnectionFactory(
                        credentials.username(),
                        credentials.password(),
                        brokerUrl
                );

        factory.setTrustAllPackages(false);

        return factory;
    }

    @Bean
    public JmsTransactionManager jmsTransactionManager(
            ConnectionFactory connectionFactory) {

        return new JmsTransactionManager(connectionFactory);
    }

    @Bean
    public DefaultJmsListenerContainerFactory jmsListenerContainerFactory(
            ConnectionFactory connectionFactory,
            JmsTransactionManager transactionManager) {

        DefaultJmsListenerContainerFactory factory =
                new DefaultJmsListenerContainerFactory();

        factory.setConnectionFactory(connectionFactory);

        factory.setTransactionManager(transactionManager);

        factory.setConcurrency("3-10");

        factory.setSessionTransacted(true);

        return factory;
    }
}