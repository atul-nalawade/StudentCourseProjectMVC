package tech.hub.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import tech.hub.model.MaterialModel;

@Repository
public class StudyMaterialRepo {

	@Autowired
	JdbcTemplate template;

	public boolean isSave(MaterialModel model) {
		int value = template.update("insert into studymaterial values('0',?,?,?)", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getName());
	            ps.setString(2, model.getMaterial().getOriginalFilename());
	            
			}
		});
		return value > 0 ? true : false;
	}
	
	public List<MaterialModel> getAllMaterials() {

	    String sql =
	    "SELECT s.smid, c.cname, s.topic_name, s.file_name " +
	    "FROM course c " +
	    "INNER JOIN studymaterial s ON c.cid=s.cid";

	    return template.query(sql, (rs,rowNum)->{

	        MaterialModel m = new MaterialModel();

	        m.setId(rs.getInt("smid"));
	        m.setName(rs.getString("topic_name"));
	        m.setFileName(rs.getString("file_name"));
	        m.setCourseName(rs.getString("cname"));
	        return m;

	    });
	}
}
