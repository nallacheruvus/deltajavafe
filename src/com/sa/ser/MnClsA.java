package com.sa.ser;

import java.net.InetSocketAddress;
import java.nio.file.Path;
import java.util.Map;

import com.sun.net.httpserver.SimpleFileServer;

public class MnClsA {
	public static void main(String[] args) {
		//Java-9
		Map<Integer, String> myMap=Map.ofEntries(
				Map.entry(1, "Physics"),
				Map.entry(2, "Geo Physics"),
				Map.entry(3, "Nuclear Physics"),
				Map.entry(4, "Quantum Physics"),
				Map.entry(5, "High temperature Physics")
				);
		myMap.entrySet().iterator().forEachRemaining(n->{
			System.out.println(n.getKey()+" "+n.getValue());
		});
	}

	private static void methA() {
		// java-18
		var server = SimpleFileServer.createFileServer(new InetSocketAddress(8000), Path.of("c:\\delhiofficefiles\\"),
				SimpleFileServer.OutputLevel.INFO);
		server.start();
		System.out.println("File server started!");
	}
}
