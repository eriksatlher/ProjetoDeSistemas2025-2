/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package br.ufes.optional.exerciciooptional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Optional;

public class ExercicioOptional {

    public static void main(String[] args) {
        AtivoRepository repository = new AtivoRepository();
        Optional<Ativo> ativoOpt1 = repository.findByCodigo("PETR4");
        
        if (ativoOpt1.isPresent()) {
            Ativo a = ativoOpt1.get();
            System.out.println("Ativo encontrado: " + a.getNome());
        } else {
            System.out.println("Ativo não encontrado.");
        }
        Ativo ativo = repository.findByCodigo("VALE3").get();
        System.out.println("Ativo encontrado: " + ativo.getNome());
        Optional<Ativo> optXpTo1 = repository.findByCodigo("XPTO");
        Ativo ativoOrElse;
        if (optXpTo1.isPresent()) {
            ativoOrElse = optXpTo1.get();
        } else {
            ativoOrElse = new Ativo("XPTO", "Ativo Desconhecido", BigDecimal.ZERO,
                    LocalDate.now());
        }
        System.out.println("Ativo: " + ativoOrElse.getNome());
        Optional<Ativo> optXpTo2 = repository.findByCodigo("XPTO");
        Ativo ativoOrElseGet;
        if (optXpTo2.isPresent()) {
            ativoOrElseGet = optXpTo2.get();
        } else {
            ativoOrElseGet = new Ativo("XPTO", "Ativo Padrão", BigDecimal.ZERO, LocalDate.now());
        }
        System.out.println("Ativo: " + ativoOrElseGet.getNome());
        Optional<Ativo> optXpTo3 = repository.findByCodigo("XPTO");
        try {
            Ativo ativoOrElseThrow;
            if (optXpTo3.isPresent()) {
                ativoOrElseThrow = optXpTo3.get();
            } else {
                throw new NoSuchElementException("Ativo não encontrado!");
            }
            System.out.println("Ativo: " + ativoOrElseThrow.getNome());
        } catch (NoSuchElementException e) {
            System.out.println(e.getMessage());
        }
        Optional<Ativo> optWeg = repository.findByCodigo("WEGE3");
        if (optWeg.isPresent()) {
            Ativo a = optWeg.get();
            System.out.println("Ativo encontrado: " + a.getNome());
        }
    }
}
