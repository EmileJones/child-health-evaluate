package personal.sun.project.hospital.assess;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
<<<<<<< HEAD
=======
import personal.sun.project.hospital.enumeration.InspectType;
>>>>>>> develop
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.project.hospital.service.IAssessFileService;

import java.io.*;
import java.net.URL;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class IAssessFileServiceTest {
    @Autowired
    IAssessFileService assessFileService;

    @Test
    @Order(1)
    public void testInsert() throws IOException {
        InputStream testInputStream = IAssessFileServiceTest.class.getClassLoader().getResourceAsStream("testData.xlsx");
        try {
<<<<<<< HEAD
            InputStream inputStream = assessFileService.assessFile(testInputStream);
=======
            InputStream inputStream = assessFileService.assessFile(testInputStream, InspectType.IN_RANGE, 1L);
>>>>>>> develop
            FileOutputStream fileOutputStream = new FileOutputStream("result.xlsx");
            inputStream.transferTo(fileOutputStream);
            fileOutputStream.close();
        } catch (IllegalExcelFormatException e) {
            e.getInvalidCells().forEach(System.out::println);
        }
    }
}
