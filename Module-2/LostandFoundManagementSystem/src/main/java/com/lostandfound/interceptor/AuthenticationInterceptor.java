package com.lostandfound.interceptor;

import org.apache.struts2.ActionInvocation;
import org.apache.struts2.interceptor.Interceptor;

import java.util.Map;

public class AuthenticationInterceptor implements Interceptor {

    @Override
    public void destroy() {
    }

    @Override
    public void init() {
    }

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {
        Map<String, Object> session = invocation.getInvocationContext().getSession();
        
        String actionName = invocation.getProxy().getActionName();
        // Only protect 'admin', 'verifyFoundItem', 'resolveItem'
        if (actionName.startsWith("admin") || actionName.equals("verifyFoundItem") || actionName.equals("resolveItem")) {
            Boolean isAdmin = (Boolean) session.get("isAdmin");
            if (isAdmin == null || !isAdmin) {
                return "loginRedirect";
            }
        }

        return invocation.invoke();
    }
}
