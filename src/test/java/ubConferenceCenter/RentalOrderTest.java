package ubConferenceCenter;

import com.fp.code.ubConferenceCenter.RentalItem;
import com.fp.code.ubConferenceCenter.RentalOrder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.fp.code.ubConferenceCenter.RentalOrder.Totals;
import com.fp.code.ubConferenceCenter.bonuses.CookieBonus;
import com.fp.code.ubConferenceCenter.catalogitems.Coffee;
import com.fp.code.ubConferenceCenter.catalogitems.Cookies;
import com.fp.code.ubConferenceCenter.catalogitems.LargeRoom;
import com.fp.code.ubConferenceCenter.catalogitems.Projector;
import com.fp.code.ubConferenceCenter.catalogitems.SmallRoom;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RentalOrderTest {
    private final SmallRoom SMALL_ROOM = new SmallRoom();
    private final LargeRoom LARGE_ROOM = new LargeRoom();
    private final Coffee COFFEE = new Coffee();
    private final Cookies COOKIES = new Cookies();
    private final Projector PROJECTOR = new Projector();
    private RentalOrder order;

    @BeforeEach
    void setUp() {
        order = new RentalOrder("Customer Name");
        order.addBonus(new CookieBonus());
    }

    private void assertTotalAndTax(int subtotal, int tax) {
        Totals totals = order.getTotals();
        assertEquals(subtotal, totals.subtotal());
        assertEquals(tax, totals.tax());
    }

    private void assertTypeDaysUnitTotalTax(RentalItem item, String type,
                                            int days, int unitPrice,
                                            int price, int tax) {
        assertEquals(type, item.type());
        assertEquals(days, item.days());
        assertEquals(unitPrice, item.unitPrice());
        assertEquals(price, item.price());
        assertEquals(tax, item.tax());
    }

    @Test
    public void oneSmallRoomForOneDay() throws Exception {
        assertEquals("Customer Name", order.getCustomerName());
        order.rent(SMALL_ROOM, 1);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 1, 100, 100, 5);
        assertTotalAndTax(100, 5);
    }

    @Test
    public void oneSmallRoomForTwoDays() throws Exception {
        order.rent(SMALL_ROOM, 2);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 2, 100, 200, 10);
        assertTotalAndTax(200, 10);
    }

    @Test
    public void oneLargeRoomForThreeDays() throws Exception {
        order.rent(LARGE_ROOM, 3);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "LARGE_ROOM", 3, 150, 450, 23);
        assertTotalAndTax(450, 23);
    }

    @Test
    public void oneSmallRoomForFiveDays() throws Exception {
        order.rent(SMALL_ROOM, 5);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 5, 100, 450, 23);
        assertTotalAndTax(450, 23); /* 10% discount */
    }

    @Test
    public void twoSmallRoomsForOneDay() throws Exception {
        order.rent(SMALL_ROOM, 1);
        order.rent(SMALL_ROOM, 1);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(2, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 1, 100, 100, 5);
        assertTypeDaysUnitTotalTax(receipt[1], "SMALL_ROOM", 1, 100, 100, 5);
        assertTotalAndTax(200, 10);
    }

    @Test
    public void oneSmallRoomAndCoffeeForOneDay() throws Exception {
        order.rent(SMALL_ROOM, 1);
        order.rent(COFFEE, 1);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(2, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 1, 100, 100, 5);
        assertTypeDaysUnitTotalTax(receipt[1], "COFFEE", 1, 10, 10, 0);
        assertTotalAndTax(110, 5); /* No tax on coffee */
    }

    @Test
    public void oneSmallRoomAndCookiesForOneDay() throws Exception {
        order.rent(SMALL_ROOM, 1);
        order.rent(COOKIES, 1);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(2, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 1, 100, 100, 5);
        assertTypeDaysUnitTotalTax(receipt[1], "COOKIES", 1, 15, 15, 0);
        assertTotalAndTax(115, 5); /* No tax on cookies */
    }

    @Test
    public void oneSmallRoomCookiesCoffeeForFiveDays() throws Exception {
        order.rent(SMALL_ROOM, 5);
        order.rent(COFFEE, 5);
        order.rent(COOKIES, 5);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(3, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "SMALL_ROOM", 5, 100, 450, 23);
        assertTypeDaysUnitTotalTax(receipt[1], "COFFEE", 5, 10, 50, 0);
        assertTypeDaysUnitTotalTax(receipt[2], "COOKIES", 5, 15, 75, 0);
        /* 10% discount on room but not on coffee */
        assertTotalAndTax(575, 23);
    }

    @Test
    public void oneLargeRoomAndCoffeeForWeekGetsCookies() throws Exception {
        order.rent(LARGE_ROOM, 5);
        order.rent(COFFEE, 5);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(3, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "LARGE_ROOM", 5, 150, 675, 34);
        assertTypeDaysUnitTotalTax(receipt[1], "COFFEE", 5, 10, 50, 0);
        assertTypeDaysUnitTotalTax(receipt[2], "COOKIES", 5, 0, 0, 0);
    }

    @Test
    public void oneProjectorForThreeDays() throws Exception {
        order.rent(PROJECTOR, 3);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "PROJECTOR", 3, 50, 150, 8);
        assertTotalAndTax(150, 8); /* 5% tax, no discount */
    }

    @Test
    public void oneProjectorForFiveDaysNoDiscount() throws Exception {
        order.rent(PROJECTOR, 5);
        RentalItem[] receipt = order.getReceipt();
        assertEquals(1, receipt.length);
        assertTypeDaysUnitTotalTax(receipt[0], "PROJECTOR", 5, 50, 250, 13);
        assertTotalAndTax(250, 13); /* 5% tax, no discount even for 5 days */
    }
}
