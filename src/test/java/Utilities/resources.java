package Utilities;

public enum resources {
	
	CreatePostAPI("/posts"),
	GetPostAPI("/posts/{id}"),
	UpdatePostAPI("/posts/{id}"),
	DeletePostAPI("/posts/{id}");
	private String links;
	
	resources(String links){
		
		this.links=links;
	}
	
	public String gelinks() {
		
		return links;
	}
}
