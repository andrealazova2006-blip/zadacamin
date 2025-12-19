package min;

public class Min {
int Min;
void MinFun (int n1, int n2) {
	Min = n1;
	if (Min>n2) 
	    Min = n2;
	System.out.println ("Od broevite "+n1+" i "+n2+" e pomal "+Min);
}
	void MinFun (int n1, int n2, int n3) {
		Min = n1;
		if (Min>n2)
			Min = n2;
		if(Min>n3)
			Min=n3;
		System.out.println("Od broevite "+n1+", "+n2+", "+n3+" najmal e " + Min);
	}
			public static void main(String[]args) {
				Min najmal = new Min();
				najmal.MinFun(11 , 6);
				najmal.MinFun(6,  3, 4);
	}
}
