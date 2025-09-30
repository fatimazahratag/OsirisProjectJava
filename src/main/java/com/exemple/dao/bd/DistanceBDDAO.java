// DistanceBDDAO.java
package com.exemple.dao.bd;

import com.exemple.dao.DistanceDAO;
import com.exemple.model.Vol;
import com.exemple.dao.bd.mapper.VolRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DistanceBDDAO implements DistanceDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public double getDistance(String ad, String aa) {
        try {
            String sql = "SELECT ad, aa, distance FROM vols WHERE ad = ? AND aa = ?";
            RowMapper<Vol> rowMapper = new VolRowMapper();
            List<Vol> vols = jdbcTemplate.query(sql, rowMapper, ad, aa);
            return vols.isEmpty() ? -1 : vols.get(0).getDistance();
        } catch (EmptyResultDataAccessException e) {
            return -1;
        }
    }
}
