package interfaces;



	
		interface MyInterface {
		    int VALUE = 100;  // public static final automatically
		}

		class Test implements MyInterface {
		    void show() {
		        System.out.println("Value = " + VALUE);
		    }
		}

		public class VarsinInterface {
		    public static void main(String[] args) {
		        Test obj = new Test();
		        obj.show();
		    }
		}

