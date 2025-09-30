package com.exemple.dao.bd.mapper;

import com.exemple.model.Vol;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class VolRowMapper implements RowMapper<Vol> {
    @Override
    public Vol mapRow(ResultSet rs, int rowNum) throws SQLException {
        Vol vol = new Vol();
        vol.setAd(rs.getString("ad"));
        vol.setAa(rs.getString("aa"));
        vol.setDistance(rs.getDouble("distance"));
        return vol;
    }
}
