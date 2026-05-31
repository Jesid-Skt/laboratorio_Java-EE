package view;

import entity.Customer;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import javax.faces.event.AjaxBehaviorEvent;
import session.CustomerFacadeLocal;

@Named("customerSearchBean")
@SessionScoped
public class CustomerSearchBean implements Serializable {

    @EJB
    private CustomerFacadeLocal customerFacade;

    private String nombre = "";
    private List<Customer> list;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Customer> getListByName() {
        if (list == null) {
            list = customerFacade.findAll(); // carga inicial
        }
        return list;
    }

    public void nombreChangeListener(AjaxBehaviorEvent event) {
        list = customerFacade.findByName(nombre); // filtro dinámico
    }
}
