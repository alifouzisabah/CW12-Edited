package base.repository.impl;

import DBUtils.DBUtil;
import base.model.BaseModel;
import base.repository.BaseRepository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepositoryImpl<TYPE> implements BaseRepository<TYPE> {
    DBUtil dbUtil = new DBUtil();

    public abstract String getTableName();

    public abstract TYPE mapResultSet(ResultSet resultSet) throws SQLException;

    @Override
    public void delete(Integer id) {
        String sql = "delete from " + getTableName() + " where id = ?" ;
        dbUtil.updateQuery(sql, id);
    }

    @Override
    public Optional<TYPE> findById(Integer id) throws SQLException {
        String sql = "select * from " + getTableName() + " where id = ?";
        ResultSet result = dbUtil.executeQuery(sql, id);
        if (result.next()){
            TYPE type = mapResultSet(result);
            return Optional.ofNullable(type);

        }else return Optional.empty();
    }

    @Override
    public List<TYPE> findAll() {
        List<TYPE> entityList = new ArrayList<>();
        String sql = "select * from " + getTableName();
        ResultSet result = dbUtil.executeQuery(sql);
        try {
            while (result.next()) {
                entityList.add(mapResultSet(result));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return entityList;
    }
}
