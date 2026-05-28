package com.lostandfound.action;

import com.lostandfound.config.ApplicationContext;
import com.lostandfound.model.LostFoundItem;
import org.apache.struts2.ActionContext;
import org.apache.struts2.ActionSupport;

import java.util.List;
import java.util.Map;

public class HomeAction extends ActionSupport {

    private List<LostFoundItem> recentItems;

    @Override
    public String execute() {
        recentItems = ApplicationContext.itemService().getRecentItems(15);

        Map<String, Object> session = ActionContext.getContext().getSession();
        Object flashMessage = session.remove("flashMessage");
        if (flashMessage instanceof String msg && !msg.isBlank()) {
            addActionMessage(msg);
        }
        return SUCCESS;
    }

    public List<LostFoundItem> getRecentItems() {
        return recentItems;
    }
}
