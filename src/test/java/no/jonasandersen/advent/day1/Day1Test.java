package no.jonasandersen.advent.day1;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class Day1Test {

  @Test
  void exampleHighest() {
    var ids =
        List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76);

    int computed = Solver.solve(new ArrayList<>(ids), false);

    assertThat(computed).isEqualTo(186276);
  }

  @Test
  void exampleLowest() {
    var ids =
        List.of(57, 57, 55, 57, 76, 78, 57, 45, 43, 78, 43, 76, 43, 78, 57, 45, 57, 76, 43, 43, 76);

    int computed = Solver.solve(new ArrayList<>(ids), true);

    assertThat(computed).isEqualTo(193050);
  }


  @Test
  void ThreeHighest() throws IOException {
    try (FileReader fileReader = new FileReader(getClass().getResource("/input.txt").getFile())) {
      List<String> strings = fileReader.readAllLines();
      List<Integer> ids = strings.stream().map(Integer::valueOf).toList();

      int computed = Solver.solve(new ArrayList<>(ids), false);

      System.out.println(computed);

      assertThat(computed).isEqualTo(43206436);
    }
  }

  @Test
  void ThreeLowest() throws IOException {
    try (FileReader fileReader = new FileReader(getClass().getResource("/input.txt").getFile())) {
      List<String> strings = fileReader.readAllLines();
      List<Integer> ids = strings.stream().map(Integer::valueOf).toList();

      int computed = Solver.solve(new ArrayList<>(ids), true);

      System.out.println(computed);

      assertThat(computed).isEqualTo(69086280);
    }
  }
}
