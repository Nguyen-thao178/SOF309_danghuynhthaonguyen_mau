package com.demo.testng;

import com.demo.model.User;
import com.demo.repository.DataStore;
import com.demo.service.ClinicService;
import com.demo.servlet.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.testng.Assert;
import org.testng.annotations.*;
import static org.mockito.Mockito.*;

public class ClinicServletTestNG {
    private HttpServletRequest req;
    private HttpServletResponse resp;
    private HttpSession session;
    private RequestDispatcher dispatcher;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        DataStore.getInstance().reset();
        req = mock(HttpServletRequest.class);
        resp = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        dispatcher = mock(RequestDispatcher.class);
        when(req.getContextPath()).thenReturn("");
        when(req.getSession(true)).thenReturn(session);
        when(req.getRequestDispatcher(anyString())).thenReturn(dispatcher);
    }

    private void param(String key, String value) {
        when(req.getParameter(key)).thenReturn(value);
    }

    private void credentials(String password) {
        param("username", "admin");
        param("password", password);
    }

    private void registration(String confirm) {
        param("username", "newuser");
        param("email", "new@test.vn");
        param("password", "Admin123");
        param("confirmPassword", confirm);
    }

    private void redirect(String path) throws Exception {
        verify(resp).sendRedirect(path);
    }

    private void view(String name) throws Exception {
        verify(req).getRequestDispatcher("/WEB-INF/views/" + name + ".jsp");
        verify(dispatcher).forward(req, resp);
    }

    private void error(String name) throws Exception {
        verify(req).setAttribute(eq("error"), anyString());
        view(name);
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_01() throws Exception {
        new LoginServlet().doGet(req, resp);
        view("login");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_02() throws Exception {
        credentials("Admin123");
        new LoginServlet().doPost(req, resp);
        verify(session).setAttribute(eq("currentUser"), any(User.class));
        redirect("/services");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_03() throws Exception {
        new RegisterServlet().doGet(req, resp);
        view("register");
    }

    @Test(groups = {"smoke", "regression"})
    public void TC_NG_04() throws Exception {
        when(req.getSession(false)).thenReturn(session);
        new LogoutServlet().doGet(req, resp);
        verify(session).invalidate();
        redirect("/login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_05() throws Exception {
        credentials("wrong");
        new LoginServlet().doPost(req, resp);
        error("login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_06() throws Exception {
        registration("Admin123");
        new RegisterServlet().doPost(req, resp);
        redirect("/login?registered=true");
    }

    @Test(groups = {"regression"})
    public void TC_NG_07() throws Exception {
        registration("wrong");
        new RegisterServlet().doPost(req, resp);
        error("register");
    }

    @Test(groups = {"regression"})
    public void TC_NG_08() throws Exception {
        new ServiceServlet().doGet(req, resp);
        redirect("/login");
    }

    @Test(groups = {"regression"})
    public void TC_NG_09() throws Exception {
        param("action", "delete");
        param("id", "1");
        new ServiceServlet().doPost(req, resp);
        Assert.assertNotNull(new ClinicService().findById(1), "DV-001");
        redirect("/login");
    }
}
