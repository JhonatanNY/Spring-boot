package com.example.app.springboot_crud.security;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;
// Sirve para centralizar valores que utilizarás al trabajar con JWT.
public class TokenJwtConfig {

    public static final SecretKey  SECRET_KEY = Jwts.SIG.HS256.key().build(); //Genera una clave secreta compatible con el algoritmo HS256.
    public static final String PREFIX_TOKEN = "Bearer ";
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String CONTENT_TYPE = "application/json";

}
