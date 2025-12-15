package Utilities;
public class PayLoad {

	 public static String createPostPayload(String title, String body, int userId) {
	        return "{\n" +
	                "  \"title\": \"" + title + "\",\n" +
	                "  \"body\": \"" + body + "\",\n" +
	                "  \"userId\": " + userId + "\n" +
	                "}";
	    }
	 
	 public static pojo UpdatePayload (String title) {
		 
		 pojo pj = new pojo();
		 pj.setTitle(title);
		
		 
		 return pj;
	 }
}
