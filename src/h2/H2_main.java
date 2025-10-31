package h2;

public class H2_main {

	public static void main(String[] args) {
		int i = 12, j = 13, k = 11, min = 1, max = 100;

		if (k > i && k > j) {
			max = max = k;
		}
		if (j > k && j > i) {
			max = max = j;
		}
		if (i > k && i > j) {
			max = max = i;
		}
		if (k < i && k < j) {
			min = min = k;
		}
		if (j < i && j < k) {
			min = min = j;
		}
		if (i < k && i < j) {
			min = min = i;
		}
		System.out.println(max);
		System.out.println(min);
	}
}
