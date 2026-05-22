import com.opencsv.bean.*;

import java.io.*;

import java.util.*;

public class
StateCensusAnalyser {

    public int
    loadCensusData(
            String path)
            throws Exception{

        Reader reader =
                new FileReader(
                        path
                );

        CsvToBean
                <CSVStateCensus>

                csv=

                new CsvToBeanBuilder
                        <CSVStateCensus>(
                        reader
                )

                        .withType(
                                CSVStateCensus.class
                        )

                        .build();

        List<CSVStateCensus>
                list=

                csv.parse();

        return list.size();

    }

    public int
    loadStateCode(
            String path)
            throws Exception{

        Reader reader=
                new FileReader(
                        path
                );

        CsvToBean
                <CSVStateCode>

                csv=

                new CsvToBeanBuilder
                        <CSVStateCode>(
                        reader
                )

                        .withType(
                                CSVStateCode.class
                        )

                        .build();

        List<CSVStateCode>
                list=

                csv.parse();

        return list.size();

    }

}