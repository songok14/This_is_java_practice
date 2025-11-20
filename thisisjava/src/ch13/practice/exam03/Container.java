package ch13.practice.exam03;

public class Container<K, V> {
	private K key;
	private V value;

	public K getKey() {
		return this.key;
	}

	public V getValue() {
		return this.value;
	}

	public void setKey(K key, V value) {
		this.key = key;
		this.value = value;
	}
}
