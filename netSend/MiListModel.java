package netSend;

import javax.swing.DefaultListModel;

/**
 *
 * @author  raul.cruz
 */
public class MiListModel extends DefaultListModel {
    
    /** Creates a new instance of MiListModel */
    public MiListModel(String [] datos) {
        for (int i = 0; i < datos.length; i++) {
            String dato = datos[i];
            this.add(i, dato);
        }
    }
}