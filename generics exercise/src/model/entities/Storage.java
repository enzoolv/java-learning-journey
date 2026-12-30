package model.entities;

import java.util.ArrayList;
import java.util.List;

public class Storage <T>{
	
	private List<T> list = new ArrayList<>();

	public List<T> getList() {
		return list;
	}
	
	public void add(T item) {
		list.add(item);
	}	
	
	public List<T> getItems() {
		return list;
	}
}
