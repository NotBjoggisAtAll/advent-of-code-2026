package no.jonasandersen.advent.day1;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class Solver {

  public static int solve(List<Integer> ids, boolean lowest) {

    Map<Integer, Integer> calculatedIds = new HashMap<>();
    for (Integer id : ids) {
      if (calculatedIds.containsKey(id)) {
        calculatedIds.compute(id, (integer, count) -> ++count);
      } else {
        calculatedIds.put(id, 1);
      }
    }

    var list =
        calculatedIds.entrySet().stream()
            .sorted(Entry.comparingByValue(Comparator.reverseOrder()))
            .toList();

    int keyId1 = 0;
    int keyId2 = keyId1 + 1;
    int keyId3 = keyId1 + 2;

    if (lowest) {
      keyId1 = list.size() - 1;
      keyId2 = keyId1 - 1;
      keyId3 = keyId1 - 2;
    }

    Integer key1 = list.get(keyId1).getKey();
    Integer key2 = list.get(keyId2).getKey();
    Integer key3 = list.get(keyId3).getKey();

    return (key1 * key2 * key3);
  }
}
