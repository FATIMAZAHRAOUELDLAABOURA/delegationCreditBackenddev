package com.Partenariat.Partenariat.Dtos;


public class RubriqueTypeDTO {
    private String name;
    private String nomArabe;

    public RubriqueTypeDTO(String name, String nomArabe) {
        this.name = name;
        this.nomArabe = nomArabe;
    }

    public String getName() {
        return name;
    }

    public String getNomArabe() {
        return nomArabe;
    }
}

