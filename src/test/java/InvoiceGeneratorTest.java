
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InvoiceGeneratorTest {

    @Test
    void givenDistanceAndTime_ShouldReturnFare() {

        InvoiceGenerator invoiceGenerator =
                new InvoiceGenerator();

        double fare =
                invoiceGenerator.calculateFare(
                        2.0,
                        5
                );

        assertEquals(
                25.0,
                fare
        );
    }

    @Test
    void givenLessDistance_ShouldReturnMinimumFare() {

        InvoiceGenerator invoiceGenerator =
                new InvoiceGenerator();

        double fare =
                invoiceGenerator.calculateFare(
                        0.1,
                        1
                );

        assertEquals(
                5.0,
                fare
        );
    }

    @Test
    void givenMultipleRides_ShouldReturnTotalFare() {

        Ride[] rides = {

                new Ride(
                        2.0,
                        5
                ),

                new Ride(
                        3.0,
                        10
                )

        };

        InvoiceGenerator invoiceGenerator =
                new InvoiceGenerator();

        double totalFare =
                invoiceGenerator.calculateFare(
                        rides
                );

        assertEquals(
                65.0,
                totalFare
        );
    }

    @Test
    void givenMultipleRides_ShouldReturnInvoiceSummary() {

        Ride[] rides = {

                new Ride(
                        2.0,
                        5
                ),

                new Ride(
                        3.0,
                        10
                )

        };

        InvoiceGenerator invoiceGenerator =
                new InvoiceGenerator();

        InvoiceSummary summary =
                invoiceGenerator.calculateSummary(
                        rides
                );

        assertEquals(
                2,
                summary.getNumberOfRides()
        );

        assertEquals(
                65.0,
                summary.getTotalFare()
        );

        assertEquals(
                32.5,
                summary.getAverageFare()
        );
    }
}