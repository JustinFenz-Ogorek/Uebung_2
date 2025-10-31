package h3;

public class H3_main {

	public static void main(String[] args) {
		int i=1011,j=150,k=-10;
		boolean t;
		t = (i>j);
		boolean u;
		u = (i>200);
		boolean v;
		v = (j>100);
		if (t==true) {if (u==false) {if (v==false) {k=1;
				}}}
		if (t==true) {if (u==true) {if (v==false) {k=2;
		}}}
		if (t==false) {if (u==false) {if (v==true) {k=3;
		}}}
		if (t==false) {if (u==false) {if (v==false) {k=4;
		}}}
		System.out.println(k);

}}
