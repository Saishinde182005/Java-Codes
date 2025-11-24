class Outer {
	int x = 10;
	void fun(){
		System.out.println("In Fun");
	}

	//1) Normal Inner Class
	/*class Inner {
		int x = 30;
		void dispInner(){
			System.out.println("In Disp Inner Method");
		}
	}*/

	//2) Method Local Inner Class

	/*void dispOuter(){
		int x = 50;
		System.out.println("In Disp Outer Method");

		class Inner {
			void dispInner(){
				System.out.println("In Disp Inner Method");
				System.out.println("Inner x : "+x);
				System.out.println("Outer x : "+Outer.this.x);
			}
		}
		
		Inner inobj = new Inner();
		inobj.dispInner();
	}

	void dispOuter2(){

		class Inner {
			void dispInner(){
				System.out.println("IN Ineer 2");
			}
	        }

		Inner inobj2 = new Inner();
		inobj2.dispInner();
	}*/
}

class Client {
	public static void main(String[] args){
		Outer outobj = new Outer();
		//outobj.dispOuter();
		System.out.println("Outer x : "+outobj.x);

		// Normal Inner Class Call

	/*	Outer.Inner inobj = outobj.new Inner();
		inobj.dispInner();
		System.out.println("Inner x : "+inobj.x);

		Outer.Inner inobj2 = new Outer().new Inner();
		inobj2.dispInner();
	*/

		//Method Local Inner Class Call
		
	        //outobj.dispOuter();
	        //outobj.dispOuter2();

		// 3) Annonymous Inner Class

		Outer obj = new Outer(){
			void fun(){                                 // Overriding
				System.out.println("In Annonymous Class Fun");
			}
		};
		obj.fun();

		Outer obj2 = new Outer(){

		};
		obj2.fun();
	}
}

