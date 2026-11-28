import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigInteger;

public class Main {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n = Integer.parseInt(br.readLine());
		int half = n / 2;
		
		BigInteger bi = new BigInteger("1");
		for(int i = n; i > half; i--) {
			bi = bi.multiply(new BigInteger(String.valueOf(i)));
		}
		
		int div = 2 << (half-1);
		bi = bi.divide(new BigInteger(String.valueOf(div)));
		
		System.out.println(bi);
	}
}