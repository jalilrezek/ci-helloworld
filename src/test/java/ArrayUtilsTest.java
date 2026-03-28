import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ArrayUtilsTest {

    @Test
    public void testFindLastNull() {
        assertThrows(NullPointerException.class, () -> {ArrayUtils.findLast(null, 3);});
    }

    @Test
    public void testFindLastEmpty() {
        assertEquals(-1, ArrayUtils.findLast(new int[]{}, 3));
    }

    @Test
    public void testFindLastNonExistent() {
        assertEquals(-1, ArrayUtils.findLast(new int[]{1, 2}, 3));
    }

    @Test
    public void testFindLastExistsFirstElement() {
        assertEquals(0, ArrayUtils.findLast(new int[]{2, 3, 5}, 2));
    }

    @Test
    public void testOddOrPosNull() {
        assertThrows(NullPointerException.class, () -> {ArrayUtils.oddOrPos(null);});
    }

    @Test
    public void testOddOrPosAllPositives() {
        assertEquals(3, ArrayUtils.oddOrPos(new int[]{1, 2, 3}));
    }

    @Test
    public void testOddOrPositiveBothPositivesAndNegatives() {
        assertEquals(3, ArrayUtils.oddOrPos(new int[]{-3, -2, 0, 1, 4}));
    }

    // Tests for countOf to achieve 100% branch coverage

    @Test
    public void testCountOfTargetPresent() {
        // Covers the branch where a == target (true)
        assertEquals(2, ArrayUtils.countOf(new int[]{1, 2, 3, 2, 5}, 2));
    }

    @Test
    public void testCountOfTargetAbsent() {
        // Covers the branch where a == target is always false
        assertEquals(0, ArrayUtils.countOf(new int[]{1, 2, 3}, 4));
    }

    @Test
    public void testCountOfEmptyArray() {
        // Covers the case where the loop body is never entered
        assertEquals(0, ArrayUtils.countOf(new int[]{}, 1));
    }
}
