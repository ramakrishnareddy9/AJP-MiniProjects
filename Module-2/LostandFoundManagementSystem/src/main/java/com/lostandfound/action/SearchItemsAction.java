package com.lostandfound.action;

import com.lostandfound.config.ApplicationContext;
import com.lostandfound.model.ItemType;
import com.lostandfound.model.LostFoundItem;
import org.apache.struts2.ActionSupport;

import java.util.List;
import org.apache.struts2.interceptor.parameter.StrutsParameter;

public class SearchItemsAction extends ActionSupport {

    private String query;
    private String itemType = ItemType.FOUND.name();
    private List<LostFoundItem> results;

    @Override
    public String execute() {
        ItemType type = ItemType.valueOf(itemType);
        results = ApplicationContext.itemService().searchItems(query, type);
        return SUCCESS;
    }

    public String getQuery() {
        return query;
    }

    @StrutsParameter
    public void setQuery(String query) {
        this.query = query;
    }

    public String getItemType() {
        return itemType;
    }

    @StrutsParameter
    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public List<LostFoundItem> getResults() {
        return results;
    }
}
