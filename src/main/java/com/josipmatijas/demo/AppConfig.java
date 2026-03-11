package com.josipmatijas.demo;

import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.core.env.Environment;

@Configuration
@Import(AppConfig.AppBeanRegistrar.class)
public class AppConfig {

    static class AppBeanRegistrar implements BeanRegistrar {

        @Override
        public void register(BeanRegistry registry, Environment env) {
            String messageSender =  env.getProperty("app.message.sender");

            switch (messageSender) {
                case "whatsapp":
                    registry.registerBean(WhatsAppMessageSender.class);
                    break;
                case "twillio":
                case null:
                default: registry.registerBean(TwillioMessageSender.class);
            }
        }
    }
}
