package This_Blocks;

public class B_Blos {
	static int i;
	static {
		i = 10;
	}
	public static void main(String[] args) {
		System.out.println(i);
	}
	static {
		i = 30;
	}
	static {
		i = 20;
	}
	static {
		i = 0;
	}

}
