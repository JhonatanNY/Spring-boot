package com.example.app.springboot_crud.security;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties (ignoreUnknown = true) //Si el JSON trae campos extra como issuedAt, ignóralos y usa solo "authority"
public abstract class SimpleGrantedAuthorityJsonCreator {

    @JsonCreator 
    public SimpleGrantedAuthorityJsonCreator(@JsonProperty("authority") String role){

    }

}
