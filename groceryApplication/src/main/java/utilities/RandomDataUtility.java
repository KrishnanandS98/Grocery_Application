package utilities;

import com.github.javafaker.Faker;

public class RandomDataUtility {

	Faker fakerObj = new Faker();

	public String randomUserName() {

		return fakerObj.name().username();

	}

	public String randomPwd() {

		return fakerObj.internet().password();

	}

	public String fullName() {

		return fakerObj.name().fullName();
	}

	public String email() {

		return fakerObj.internet().emailAddress();
	}

	public String mobile() {

		return fakerObj.phoneNumber().cellPhone();
	}
}
