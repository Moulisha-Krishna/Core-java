package svpp;
class Box1<T,J>{
	private T value;
	private J name;
	public void setValue(T value,J name) {
		this.value=value;
		this.name=name;
	}	
	public T getValue1() {
		return value;
	}
	public J getname2() {
		return name;
	}
}
public class Task {
	public static void main(String[]args) {
	Box1<Integer,String> b1=new Box1<>();
	b1.setValue(100,"mouli");
	System.out.println(b1.getValue1());
	Box1<String,Integer> b2=new Box1<>();
	b2.setValue("chandan",200);
	System.out.println(b2.getValue1());
}
}
