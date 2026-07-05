package tech.hub.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

import tech.hub.model.StudentModel;

@Repository
public class StudentRepo {

	@Autowired
	JdbcTemplate template;
	
	public boolean isAddStudent(StudentModel model)
	{
		int value = template.update("insert into student values('0',?,?,?,?)", new PreparedStatementSetter() {
			
			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getSname());
				ps.setString(2, model.getSemail());
				ps.setString(3, model.getSconatct());
				ps.setInt(4, model.getCid());
				
			}
		});
		System.out.println(value); 
		return value > 0 ? true : false;
	}
}
