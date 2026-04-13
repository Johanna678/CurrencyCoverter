/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package za.ac.tut.web.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import za.ac.tut.model.bl.CurrencyConvertorSBLocal;

/**
 *
 * @author johan
 */
public class ConversionServlet extends HttpServlet {

@EJB
private CurrencyConvertorSBLocal ccl;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Double value=Double.parseDouble(request.getParameter("value"));
        String op=request.getParameter("op");
        String outcome;
        if(op.equals("dtr")){
            Double rand=ccl.dollarToRand(value);
            outcome ="R" + value + " is equivalent to R " + rand;
        }else{
            Double dollar =ccl.randToDollar(value);
              outcome ="R" + value + " is equivalent to R " + dollar;
        }
     request.setAttribute("outcome", outcome);
     request.getRequestDispatcher("outcome.jsp").forward(request, response);
    }

  
}