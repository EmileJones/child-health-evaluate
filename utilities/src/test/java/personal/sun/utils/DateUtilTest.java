package personal.sun.utils;

import org.junit.jupiter.api.Test;

import java.util.Date;

public class DateUtilTest {
    @Test
    public void parseTest(){
        String str = "2018.5.6 2:2:5";
        Date parse = DateUtil.parse(str);
    }
}
