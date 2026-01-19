package com.cartrawler.assessment.service;

import java.util.*;
import java.util.stream.Collectors;

import com.cartrawler.assessment.car.CarResult;

public class CarProcessor {

	public static List<CarResult> process(Set<CarResult> cars) {

		List<CarResult> deduped = new ArrayList<>(new LinkedHashSet<>(cars));

		Map<Object, List<CarResult>> grouped = deduped.stream()
				.collect(Collectors.groupingBy(c -> c.isCorporate() + "-" + c.getSippGroup()));

		return grouped.values().stream().flatMap(List::stream).sorted(buildComparator()).collect(Collectors.toList());
	}

	private static Comparator<CarResult> buildComparator() {
		return Comparator.comparing(CarResult::isCorporate).reversed().thenComparing(c -> c.getSippGroup().ordinal())
				.thenComparing(CarResult::getRentalCost);
	}
}
