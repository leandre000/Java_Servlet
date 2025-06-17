package utils;

import jakarta.servlet.http.HttpSession;

public class SessionUtil {
    public static void createSession(HttpSession session,String username){
        session.setAttribute("username",username);
    }
    public  static void invalidateSession(HttpSession session){
        session.invalidate();
    }

}
