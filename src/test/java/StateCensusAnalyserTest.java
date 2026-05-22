

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StateCensusAnalyserTest {

    @Test
    void givenStateCensusCSV_ShouldReturnRecordCount()
            throws Exception {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        int count =
                analyser.loadCensusData(
                        "src/main/resources/IndiaStateCensusData.csv"
                );

        assertEquals(
                2,
                count
        );
    }

    @Test
    void givenWrongCensusFile_ShouldThrowException() {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        assertThrows(
                Exception.class,

                () -> analyser.loadCensusData(
                        "abc.csv"
                )
        );
    }

    @Test
    void givenStateCodeCSV_ShouldReturnRecordCount()
            throws Exception {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        int count =
                analyser.loadStateCode(
                        "src/main/resources/IndiaStateCode.csv"
                );

        assertEquals(
                2,
                count
        );
    }

    @Test
    void givenWrongStateCodeFile_ShouldThrowException() {

        StateCensusAnalyser analyser =
                new StateCensusAnalyser();

        assertThrows(
                Exception.class,

                () -> analyser.loadStateCode(
                        "wrong.csv"
                )
        );
    }
}