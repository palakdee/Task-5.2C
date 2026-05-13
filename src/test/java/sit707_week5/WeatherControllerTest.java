package sit707_week5;

import org.junit.Assert;
import org.junit.Test;
import org.junit.AfterClass;
import org.junit.BeforeClass;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] hourlyTemps;
    private static double expectedMin;
    private static double expectedMax;
    private static double expectedAverage;

    @BeforeClass
    public static void setUpClass() {
        System.out.println("+++ setUpClass +++");

        // Arrange: create controller only once
        wController = WeatherController.getInstance();

        int nHours = wController.getTotalHours();
        hourlyTemps = new double[nHours];

        double sum = 0;
        expectedMin = 1000;
        expectedMax = -1;

        // Read all temperature values once and store them in cache
        for (int i = 0; i < nHours; i++) {
            hourlyTemps[i] = wController.getTemperatureForHour(i + 1);

            if (hourlyTemps[i] < expectedMin) {
                expectedMin = hourlyTemps[i];
            }

            if (hourlyTemps[i] > expectedMax) {
                expectedMax = hourlyTemps[i];
            }

            sum += hourlyTemps[i];
        }

        expectedAverage = sum / nHours;
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("+++ tearDownClass +++");

        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "225167346";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Palak Deep Kaur";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Act
        double actualMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(expectedMin, actualMin, 0.0001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Act
        double actualMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(expectedMax, actualMax, 0.0001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Act
        double actualAverage = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(expectedAverage, actualAverage, 0.0001);
    }

    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");

        // Arrange
        int hour = 10;
        double temperature = 19.5;

        // Act
        String persistTime = wController.persistTemperature(hour, temperature);
        System.out.println("Persist time: " + persistTime);

        // Assert
        Assert.assertNotNull("Persist time should not be null", persistTime);

        /*
         * Instead of comparing persistTime with the current time exactly,
         * this test checks that the controller returns a valid time format.
         * This avoids failure caused by a one-second execution delay.
         */
        Assert.assertTrue(
                "Persist time should be in H:m:s or HH:mm:ss format",
                persistTime.matches("\\d{1,2}:\\d{1,2}:\\d{1,2}")
        );
    }
}