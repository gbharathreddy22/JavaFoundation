package com.dev.collectionsdemo;

//<T> --> dynamic type safety ..like it can be changed everytime based on the available data types

public interface Department <T> {
	
	public void deptId(T deptId);

}
