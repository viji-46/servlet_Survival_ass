package com.zsgs;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;



@WebServlet("/survival")
public class SurvivalServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		// inputs
		int milk = Integer.parseInt(request.getParameter("milk"));
		int sleep = Integer.parseInt(request.getParameter("sleep"));
		int backlog = Integer.parseInt(request.getParameter("backlog"));
		int leetcode = Integer.parseInt(request.getParameter("leetcode"));
		int assessment = Integer.parseInt(request.getParameter("assessment"));
		
		double score = 50;
		
		// leetcode logic 
		score += leetcode * 0.8;
		
		// assessment logic 
		score += assessment * 2;
		
		
		// sleep logic
		if(sleep >= 6 && sleep <= 8)
		{
			score += 15;
		}
		else if(sleep < 4)
		{
			score -= 20;
		}
		
		
		// backlog logic 
		score -= backlog * 5;
		
		
		if(milk >= 1 && milk <= 3)
		{
			score += 5;
		}
		else if(milk > 5)
		{
			score -= 10;
		}
		
		if(score > 100)
		{
			score = 100;
		}
		
		if(score < 0)
		{
			score = 0;
		}
		
		String title = "";
		String message = "";
		
		if(score >= 90)
		{
			title = "legendary survival";
			message = " Google recruiters are watching you";
		}
		
		else if(score >= 70)
		{
			title = "placement warrior";
			message = "You stil Have Hope";
		}
		else if(score >= 50)
		{
			title = "Average coder";
			message = "Internal marks in Danger Zone";
		}
		else
		{
			title = "Semester Goal";
			message = "RIP attendance";
		}
		
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<body style='"
		        + "font-family:Georgia, serif;"
		        + "background:linear-gradient(135deg,#0f172a,#1e3a8a,#312e81);"
		        + "display:flex;"
		        + "justify-content:center;"
		        + "align-items:center;"
		        + "height:100vh;"
		        + "margin:0;'>");

		out.println("<div style='"
		        + "background:rgba(255,255,255,0.12);"
		        + "backdrop-filter:blur(10px);"
		        + "padding:25px;"
		        + "width:320px;"
		        + "border-radius:20px;"
		        + "box-shadow:0 8px 25px rgba(0,0,0,0.4);"
		        + "text-align:center;"
		        + "border:2px solid gold;"
		        + "color:white;'>");

		out.println("<h1 style='"
		        + "color:gold;"
		        + "font-size:28px;"
		        + "margin-bottom:15px;'>Survival Report</h1>");

		out.println("<h2 style='"
		        + "font-size:32px;"
		        + "color:#FFD700;"
		        + "margin:10px 0;'>"
		        + score
		        + "%</h2>");

		out.println("<p style='"
		        + "font-size:18px;"
		        + "font-weight:bold;"
		        + "color:#E5E7EB;'>Survival Chance</p>");

		out.println("<h2 style='"
		        + "color:#FACC15;"
		        + "margin-top:15px;'>"
		        + title
		        + "</h2>");

		out.println("<p style='"
		        + "font-size:15px;"
		        + "line-height:1.6;"
		        + "color:#D1D5DB;'>"
		        + message
		        + "</p>");

		out.println("<a href='index.html' style='"
		        + "display:inline-block;"
		        + "margin-top:18px;"
		        + "padding:10px 18px;"
		        + "background:gold;"
		        + "color:#111827;"
		        + "text-decoration:none;"
		        + "border-radius:10px;"
		        + "font-weight:bold;'>Try Again</a>");

		out.println("</div>");
		out.println("</body>");
		out.println("</html>");
	}
		
}
