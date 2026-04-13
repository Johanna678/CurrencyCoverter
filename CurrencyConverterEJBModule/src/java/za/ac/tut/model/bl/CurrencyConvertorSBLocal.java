/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB30/SessionLocal.java to edit this template
 */
package za.ac.tut.model.bl;

import javax.ejb.Local;

/**
 *
 * @author johan
 */
@Local
public interface CurrencyConvertorSBLocal {

    Double dollarToRand(double dollar);

    Double randToDollar(double rand);
    
}
