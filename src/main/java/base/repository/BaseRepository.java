package base.repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BaseRepository<TYPE> {

    void delete(Integer id);

    Optional<TYPE> findById(Integer id) throws SQLException;

    List<TYPE> findAll() throws SQLException;

}
