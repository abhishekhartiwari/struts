package com.abhi;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.*;

public class LoginAction extends Action {
    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request, HttpServletResponse response) throws Exception {

        LoginForm loginForm = (LoginForm) form;
        String user = loginForm.getUsername();
        String pass = loginForm.getPassword();

        if ("admin".equals(user) && "admin123".equals(pass)) {
            return mapping.findForward("success");
        } else {
            return mapping.findForward("failure");
        }
    }
}
