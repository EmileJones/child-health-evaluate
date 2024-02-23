package personal.sun.project.hospital.assess.standarddata;

/**
 * @author sunhongfei
 */
public interface IStandardDataDB {
    /**
     * 注册IStandardFileReader，用来冲sheet中读取数据
     *
     * @param fileReader 文件读取类，用来处理sheet读取数据的细节
     */
    void register(String key, String sheetName, IStandardFileReader fileReader);

    /**
     * 获取指定的数据
     *
     * @param key 数据的key
     * @return 数据的value
     */
    <T> T get(String key, Class<T> tClass);
}
