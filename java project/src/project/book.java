package project;

public class book {
	private String title;
	private String author;
	private int cost;
	private int Noofpages;
	private int id;
    public book() {}
    public book (String title,String author,int cost,int noofpages,int id) {
    this.title=title;
    this.author=author;
    this.cost=cost;
    Noofpages=noofpages;
    this.id=id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title=title;
}
public String getAuthor(){
	return author;
}
public void setAuthor(String author) {
	this.author=author;
}
public int getcost() {
return cost;
}
public void setcost(int cost) {
	this.cost=cost;
}
public int getNoofpages() {
	return Noofpages;
}
public void setNoofpages(int noofpages) {
	Noofpages=noofpages;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id=id;
}
public void display() {
	System.out.println("Book id->" +getId());
	System.out.println("Book Title->"+getTitle());
	System.out.println("Book Author->"+getAuthor());
	System.out.println("Book Noofpages->"+getNoofpages());
	System.out.println("Book cost->"+getcost());

}
}   


    
