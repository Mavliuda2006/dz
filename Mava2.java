public class Mava2 {
	public static void main(String[] args){
		Phone phone = new Phone();

		phone.brand = "Apple";
		phone.memory = 256;
		phone.color = "white";
		phone.year = 2024;

		phone.sendingsms();
		phone.takesphoto();
		phone.calling();
	}
}
class Phone{
	String brand;
	int memory;
	String color;
	int year;

	void sendingsms(){
		System.out.println("sendingsms with "+brand);
	}
	void calling(){
		System.out.println("calling with "+brand);
	}
	void takesphoto(){
		System.out.println("takes photo with "+color+ " " +brand);
	}
    
}
	