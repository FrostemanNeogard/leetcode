package addTwoNumbers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AddTwoNumbersTest {

    private AddTwoNumbers addTwoNumbers;

    @BeforeEach
    void setup() {
        this.addTwoNumbers = new AddTwoNumbers();
    }

    @Test
    void test() {
        ListNode inputOne = new ListNode(
                2,
                new ListNode(
                        4,
                        new ListNode(3)
                )
        );

        ListNode inputTwo = new ListNode(
                5,
                new ListNode(
                        6,
                        new ListNode(4)
                )
        );

        ListNode expected = new ListNode(
                7,
                new ListNode(
                        0,
                        new ListNode(8)
                )
        );

        ListNode actual = this.addTwoNumbers.addTwoNumbers(inputOne, inputTwo);

        assertEquals(expected.val, actual.val);
        assertEquals(expected.next.val, actual.next.val);
        assertEquals(expected.next.next.val, actual.next.next.val);
    }

}
