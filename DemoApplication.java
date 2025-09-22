package com.example.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

	public static void main(String[] args) {
		int[] arr = new int[] {1,2,3,4,5};
		BinarySearch bs = new BinarySearch();
		System.out.println(bs.binarySearch(arr, 4));
	}
}
