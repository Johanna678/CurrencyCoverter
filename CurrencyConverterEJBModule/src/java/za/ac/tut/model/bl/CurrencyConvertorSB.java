/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/StatelessEjbClass.java to edit this template
 */
package za.ac.tut.model.bl;

import javax.ejb.Stateless;

/**
 *
 * @author johan
 */
@Stateless
public class CurrencyConvertorSB implements CurrencyConvertorSBLocal {
 private final Double DOLAR_RATE=20.00;
    @Override
    public Double dollarToRand(double dollar) {
        double rand = dollar*DOLAR_RATE;
        return rand;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")

    @Override
    public Double randToDollar(double rand) {
        double dollar=rand/rand;
        return dollar;
    }
    
}
