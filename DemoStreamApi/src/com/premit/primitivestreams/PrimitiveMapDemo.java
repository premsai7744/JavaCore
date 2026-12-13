package com.premit.primitivestreams;

import java.util.IntSummaryStatistics;
import java.util.List;

public class PrimitiveMapDemo  {
	public static void main(String[] args) {
		 List<Order> orders = List.of(
		            new Order("Keyboard", 2, 1734090000000L, 1499.50),
		            new Order("Mouse", 3, 1734090600000L, 699.00),
		            new Order("USB Hub", 1, 1734091200000L, 899.25)
		        );
		
		 //TotalUnits
		 int totalUnits = orders.stream()
				 		.mapToInt(Order::quantity)
				 		.sum();
		 
		 //QuantityStatistics
		 IntSummaryStatistics qtyStats = orders.stream()
				 					 	.mapToInt(Order::quantity)
				 					 	.summaryStatistics();
		
		 //LatestTimestamp
		long latestTimeStamp = orders.stream()
							   .mapToLong(Order::orderTimestampMs)
							   .max()
							   .orElse(0L);
		 
		//GrossRevenue
		double grossRevenue = orders.stream()
							 .mapToDouble((ordr)->{
								 					return ordr.unitPrice() * ordr.quantity();
							 			          }
							 )
							 .sum();
		//averageLineTotal 
		double averageLineTotal = orders.stream()
				 .mapToDouble((ordr)->{
					 					return ordr.unitPrice() * ordr.quantity();
				 			          }
				 )
				 .average()
				 .orElse(0.0);
		
		 System.out.println("totalUnits       : "+totalUnits);
		 System.out.println("qtyStats         : "+qtyStats);
		 System.out.println("latestTimeStamp  : "+latestTimeStamp);
		 System.out.println("grossRevenue     : "+grossRevenue);
		 System.out.println("averageLineTotal : "+averageLineTotal);
					
	}
}
