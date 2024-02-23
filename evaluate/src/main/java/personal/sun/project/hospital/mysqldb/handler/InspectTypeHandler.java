package personal.sun.project.hospital.mysqldb.handler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import personal.sun.project.hospital.enumeration.InspectType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author sunhongfei
 */
public class InspectTypeHandler extends BaseTypeHandler<InspectType> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, InspectType parameter, JdbcType jdbcType) throws SQLException {
        ps.setInt(i, parameter.ordinal());
    }

    @Override
    public InspectType getNullableResult(ResultSet rs, String columnName) throws SQLException {
        int value = rs.getInt(columnName);
        System.out.println(InspectType.values()[value]);
        return InspectType.values()[value];
    }

    @Override
    public InspectType getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        int value = rs.getInt(columnIndex);
        System.out.println(InspectType.values()[value]);
        return InspectType.values()[value];
    }

    @Override
    public InspectType getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return null;
    }
}
