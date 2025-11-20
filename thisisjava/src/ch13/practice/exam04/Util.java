package ch13.practice.exam04;

public class Util<K, V> {
	public static <K, V> V getValue(Pair<K, V> p, K k) {
		if (p.getKey().equals(k)) {
			return p.getValue();
		} else {
			return null;
		}

	}

}
