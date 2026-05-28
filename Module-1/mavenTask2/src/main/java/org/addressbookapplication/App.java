package org.addressbookapplication;

import org.addressbookapplication.controller.ContactController;
import org.addressbookapplication.model.ContactModel;
import org.addressbookapplication.view.ContactView;

public class App
{
    public static void main(String[] args) {
        ContactModel model = new ContactModel();
        ContactView view = new ContactView();
        ContactController controller = new ContactController(model, view);
        controller.run();
    }
}
