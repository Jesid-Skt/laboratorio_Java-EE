package view;

import javax.ejb.EJB;
import session.CustomerFacadeLocal;

public class BankingBeanAjax extends BankingBeanBase {

    @EJB
    private CustomerFacadeLocal customerFacade;

    private String message = "";

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String showBalance() {
        if (!password.equals("secret")) {
            message = "Incorrect password";
        } else {
            customer = customerFacade.findById(customerId);

            if (customer == null) {
                message = "Unknown customer";
            } else {
                message = String.format("Balance for %s %s is $%,.2f",
                        customer.getFirstname(),
                        customer.getLastname(),
                        customer.getBalance()); // ✅ corregido
            }
        }
        return null;
    }
}