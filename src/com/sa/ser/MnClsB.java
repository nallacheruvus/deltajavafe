package com.sa.ser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Version;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.Calendar;

import javax.swing.JOptionPane;

public class MnClsB {
	//java 11
	//Class factory and builder
	private static final HttpClient httpClient=HttpClient.newBuilder()
			.version(Version.HTTP_1_1)
			.connectTimeout(Duration.ofSeconds(10))
			.build();
	public static void main(String[] args) throws IOException, InterruptedException {
		methServeCall();
	}
	
	/**
	 * Makes an HTTP GET request to the JSONBin API endpoint and prints the response body to the console.
	 * This method sends a GET request to retrieve data from a specific JSONBin resource and outputs
	 * the response to standard output.
	 * 
	 * @throws IOException if an I/O error occurs when sending or receiving the HTTP request
	 * @throws InterruptedException if the operation is interrupted while waiting for the response
	 */
	public static void methServeCall() throws IOException, InterruptedException {
		HttpRequest request=HttpRequest.newBuilder()
				.GET()
				.uri(URI.create("https://api.jsonbin.io/v3/qs/69044734d0ea881f40c88ee9"))
				.build();
		HttpResponse response=httpClient.send(request, BodyHandlers.ofString());
//		JOptionPane.showMessageDialog(null, response.body().toString());
		System.out.println(response.body().toString());
	}
}
