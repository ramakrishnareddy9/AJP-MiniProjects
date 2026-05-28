package com.lostandfound.action;

import com.lostandfound.config.ApplicationContext;
import com.lostandfound.model.LostFoundItem;
import com.lostandfound.model.MatchRecord;
import org.apache.struts2.ActionSupport;

import java.util.List;

public class AdminAction extends ActionSupport {

    private Long itemId;
    private Long matchId;
    private List<LostFoundItem> pendingItems;
    private List<LostFoundItem> recentItems;
    private List<LostFoundItem> resolvedItems;
    private List<MatchRecord> matchedItems;
    private int totalItems;
    private int totalMatches;

    @Override
    public String execute() {
        pendingItems = ApplicationContext.adminService().getFoundItemsPendingVerification();
        recentItems = ApplicationContext.itemService().getRecentItems(30);
        matchedItems = ApplicationContext.matchingService().getPendingMatches();
        resolvedItems = ApplicationContext.adminService().getResolvedItems();
        totalItems = ApplicationContext.itemService().getRecentItems(1000).size();
        totalMatches = matchedItems != null ? matchedItems.size() : 0;
        return SUCCESS;
    }

    public String verifyFoundItem() {
        try {
            ApplicationContext.adminService().verifyFoundItem(itemId);
            addActionMessage("Found item verified successfully.");
            return SUCCESS;
        } catch (RuntimeException ex) {
            addActionError(ex.getMessage());
            return ERROR;
        }
    }

    public String resolveItem() {
        try {
            ApplicationContext.adminService().resolveItem(itemId);
            addActionMessage("Item marked as resolved.");
            return SUCCESS;
        } catch (RuntimeException ex) {
            addActionError(ex.getMessage());
            return ERROR;
        }
    }

    public String markItemAsReturned() {
        try {
            if (matchId != null) {
                ApplicationContext.adminService().completeMatch(matchId);
            } else if (itemId != null) {
                ApplicationContext.adminService().markItemAsReturned(itemId);
            }
            addActionMessage("Item marked as returned successfully.");
            return SUCCESS;
        } catch (RuntimeException ex) {
            addActionError(ex.getMessage());
            return ERROR;
        }
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public Long getMatchId() {
        return matchId;
    }

    public void setMatchId(Long matchId) {
        this.matchId = matchId;
    }

    public List<LostFoundItem> getPendingItems() {
        return pendingItems;
    }

    public List<LostFoundItem> getRecentItems() {
        return recentItems;
    }

    public List<LostFoundItem> getResolvedItems() {
        return resolvedItems;
    }

    public List<MatchRecord> getMatchedItems() {
        return matchedItems;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public int getTotalMatches() {
        return totalMatches;
    }
}
