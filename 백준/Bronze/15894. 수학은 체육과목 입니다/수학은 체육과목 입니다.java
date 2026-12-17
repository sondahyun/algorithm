import java.util.*;
import java.io.*;

public class Main {

	public static StringBuilder sb = new StringBuilder();
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		Long n = Long.parseLong(st.nextToken());
		
		sb.append(n * 4);
		
		System.out.println(sb);

	}

}
