package PSP_UD1;

import java.io.IOException;

public class Ej1_inheritIO {

	public static void main(String[] args) throws Exception {
		int return_code = new ProcessBuilder(Utils.sh(String.join(" ", args))).inheritIO().start().waitFor();
		
	}
}
