package tech.hub.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import tech.hub.model.CourseModel;

@Repository
public class CourseRepo {

	@Autowired
	JdbcTemplate template;

	public boolean isaddCourse(CourseModel model) {
		int value = template.update("insert into course values('0',?)", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {

				ps.setString(1, model.getCourse());
			}
		});
		return value > 0 ? true : false;
	}

	public List<CourseModel> getAllCourses() {
		List<CourseModel> list = template.query("select * from course", new RowMapper<>() {

			@Override
			public CourseModel mapRow(ResultSet rs, int rowNum) throws SQLException {
				CourseModel model = new CourseModel();
				model.setCid(rs.getInt(1));
				model.setCourse(rs.getString(2));
				return model;
			}
		});
		return list;
	}

	public boolean isDelete(int courseId) {
		int value = template.update("delete from course where cid=" + courseId);
		return value > 0 ? true : false;
	}

	public boolean isUpdateCourse(CourseModel model) {
		model.getCourse();
		model.getCid();
		int value = template.update("update course set course=? where cid =?");
		return value > 0 ? true : false;
	}
}
