//package com.example.login.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.zalando.logbook.Logbook;
//import org.zalando.logbook.Obfuscator;
//import org.zalando.logbook.core.DefaultHttpLogWriter;
//import org.zalando.logbook.core.DefaultSink;
//import org.zalando.logbook.json.JsonHttpLogFormatter;
//
//@Configuration
//public class LogbookConfig {
//
//    @Bean
//    public Logbook logbook() {
//        return Logbook.builder()
//                .sink(new DefaultSink(
//                        new JsonHttpLogFormatter(),
//                        new DefaultHttpLogWriter()
//                ))
//                .obfuscate(Obfuscator.combine(
//                        Obfuscator.header("Authorization", "X-CSRF-TOKEN", "Cookie"),
//                        Obfuscator.parameter("password", "secret")
//                ))
//                .build();
//    }
////}