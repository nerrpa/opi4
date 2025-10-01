
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import model.Dot;
import views.AreaResult;

public class TestTestTest {


        @Test
        public void test__area_hit()
        {
            Dot dot1 = new Dot();
            Dot dot2 = new Dot();
            Dot dot3 = new Dot();
            dot1.setX(1.0);
            dot1.setY(0.0);
            dot1.setR(1);
            dot2.setX(-0.2);
            dot2.setY(0.0);
            dot2.setR(1);
            dot3.setX(0.2);
            dot3.setY(0.0);
            dot3.setR(1);
            List<Dot> testData = List.of(
                    dot1,
                    dot2,
                    dot3
            );
            testData.stream()
                    .map(AreaResult::isItInArea)
                    .toList()
                    .forEach(Assertions::assertTrue);
        }
}
