package constants;

public class Constant {

	public static final String CONFIGFILE = System.getProperty("user.dir") + "\\src\\main\\resources\\config.property";

	public static final String TESTDATA = System.getProperty("user.dir")
			+ "\\src\\test\\resources\\TestSheetGroceryApn.xlsx";

	public static final String VALIDCREDENTIALERROR = System.getProperty("user.dir")
			+ "user is able to login with invalid credentials";

	public static final String VALIDUSERNAMEINVALIDPWD = System.getProperty("user.dir")
			+ "user able to login with invalid credentials";

	public static final String INVALIDUSERNAMEVALIDPWD = System.getProperty("user.dir")
			+ "user able to login with invalid credentials";

	public static final String INVALIDUSERNAMEINVALIDPWD = System.getProperty("user.dir")
			+ "user able to login with invalid credentials";

	public static final String USERLOGOUT = System.getProperty("user.dir") + "user not able to logout";

	public static final String ADMINUSERNEWUSER = System.getProperty("user.dir") + "user able to create new user";

	public static final String ADMINUSERSEARCH = System.getProperty("user.dir")
			+ "user not able to find the search result";

	public static final String ADMINUSERRESET = System.getProperty("user.dir") + "user is able to do Reset";

}
