/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import entity.Customer;

/**
 *
 * @author LUZA
 */
public abstract class BankingBeanBase {

    protected String customerId, password;
    protected Customer customer;
//Generar Sett / Gett

    public String getCustomerId() {
        return (customerId);
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getPassword() {
        return (password);
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Customer getCustomer() {
        return (customer);
    }

    public abstract String showBalance();
}
