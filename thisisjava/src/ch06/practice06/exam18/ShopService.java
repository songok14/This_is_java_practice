package ch06.practice06.exam18;

public class ShopService {
	private static ShopService shopService = new ShopService();

	private ShopService() {
	}

	public static ShopService getInstance() {
		return shopService;
	}
}
