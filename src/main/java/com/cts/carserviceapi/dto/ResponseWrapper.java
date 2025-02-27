package com.cts.carserviceapi.dto;

import lombok.Data;

@Data

public class ResponseWrapper<T> {
	
	private T object;
	private String message;
	
	public ResponseWrapper(String message) {
		this.message=message;
	}
	
	public ResponseWrapper(T object)
	{
		this.object=object;
	}

}
