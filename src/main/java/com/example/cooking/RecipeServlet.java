package com.example.cooking;
import jakarta.servlet.*;import jakarta.servlet.annotation.WebServlet;import jakarta.servlet.http.*;import java.io.IOException;
@WebServlet(urlPatterns={"/","/recipe/*","/recipe-form"})
public class RecipeServlet extends HttpServlet {
 private final RecipeStore store=RecipeStore.get();
 protected void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
 req.setCharacterEncoding("UTF-8");String path=req.getServletPath();
 if("/recipe-form".equals(path)){req.getRequestDispatcher("/WEB-INF/views/recipe-form.jsp").forward(req,res);return;}
 if("/recipe".equals(path)&&req.getPathInfo()!=null){try{long id=Long.parseLong(req.getPathInfo().substring(1));Recipe r=store.find(id);if(r==null){res.sendError(404);return;}req.setAttribute("recipe",r);req.getRequestDispatcher("/WEB-INF/views/recipe-details.jsp").forward(req,res);return;}catch(NumberFormatException e){res.sendError(404);return;}}
 String q=req.getParameter("q");req.setAttribute("recipes",q==null||q.isBlank()?store.all():store.search(q.trim()));req.setAttribute("query",q==null?"":q);req.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(req,res);
 }
 protected void doPost(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException{
 req.setCharacterEncoding("UTF-8");if("delete".equals(req.getParameter("action"))){try{store.delete(Long.parseLong(req.getParameter("id")));}catch(Exception ignored){}res.sendRedirect(req.getContextPath()+"/");return;}
 String title=v(req,"title"),cat=v(req,"category"),desc=v(req,"description"),ings=v(req,"ingredients"),steps=v(req,"instructions");int time;
 try{time=Integer.parseInt(req.getParameter("cookingTime"));}catch(Exception e){time=0;}
 if(title.isBlank()||cat.isBlank()||desc.isBlank()||ings.isBlank()||steps.isBlank()||time<1){req.setAttribute("error","Please complete every field and enter a valid cooking time.");req.getRequestDispatcher("/WEB-INF/views/recipe-form.jsp").forward(req,res);return;}
 store.add(title,cat,desc,ings,steps,time);res.sendRedirect(req.getContextPath()+"/");
 }
 private String v(HttpServletRequest r,String n){String x=r.getParameter(n);return x==null?"":x.trim();}
}
