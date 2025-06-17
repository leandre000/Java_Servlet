package filters;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
@WebFilter("/studentList")
public class AuthenticationFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig ) throws ServletException{}
    @Override
    public  void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException,ServletException{
        HttpServletRequest req = (HttpServletRequest) request;
        HttpSession session = req.getSession(false);
        if(session == null || session.getAttribute("user")==null){
            ((HttpServletResponse)response).sendRedirect("login.jsp");
        }else{
            chain.doFilter(request,response);
        }
    }
    @Override
    public  void destroy(){}
}
