// DemandeBDDAO.java
package com.exemple.dao.bd;

import com.exemple.dao.DemandeDAO;
import com.exemple.model.Demande;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

@Component
public class DemandeBDDAO implements DemandeDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void save(Demande demande) {
        String sql = "INSERT INTO demande (duree, fk_vol) VALUES (?, ?)";
        jdbcTemplate.update(sql, demande.getDuree(), demande.getFkVol());
    }
    
   // @Override
   // public List<Demande> findAll() {
   //     String sql = "SELECT * FROM demande";
     //   return jdbcTemplate.query(sql, new RowMapper<Demande>() {
          //  @Override
          //  public Demande mapRow(ResultSet rs, int rowNum) throws SQLException {
          //      Demande d = new Demande();
           //     d.setId(rs.getInt("id"));
           //     d.setDuree(rs.getDouble("duree"));
            //    d.setFkVol(rs.getInt("fk_vol"));
           //     return d;
          //  }
      //  });
   // }

}
