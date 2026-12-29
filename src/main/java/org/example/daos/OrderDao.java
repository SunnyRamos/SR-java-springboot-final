package org.example.daos;

import org.example.exceptions.DaoException;
import org.example.models.Order;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

//TODO: Add JavaDoc Comments
@Component
public class OrderDao {
    private final JdbcTemplate jdbcTemplate;

    public OrderDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public List<Order> getAll(){
        return jdbcTemplate.query("SELECT * FROM orders ORDER BY id;", this::mapToOrder);
    }


    public Order getById(int id){
        try{
            return jdbcTemplate.queryForObject("SELECT * FROM orders WHERE id=?;", this::mapToOrder, id);
        } catch(EmptyResultDataAccessException e){
            return null;
        }
    }

    public Order create(Order order){
        //id, username
        String sql = "INSERT INTO orders (username) VALUES (?);";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        try {
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, order.getUsername());
                return ps;
            }, keyHolder);

            if(keyHolder.getKey() != null){
                return getById(keyHolder.getKey().intValue());
            }
            else{
                throw new DaoException("Failed to create order.");
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to create order.");
        }
    }


    public Order update(Order order){
        //id, username
        String sql = "UPDATE orders SET username=? WHERE id=?;";
        int rowsAffected =  jdbcTemplate.update(sql, order.getUsername(), order.getId());
        if (rowsAffected == 0){
            throw new DaoException("Zero rows affected, expected at least one.");
        }
        else {
            return getById(order.getId());
        }

    }

    public int delete(int id){
        String sql = "DELETE FROM orders WHERE id=?;";
        return jdbcTemplate.update(sql, id);
    }


    private Order mapToOrder(ResultSet resultSet, int rowNumber) throws SQLException {
        String username = resultSet.getString("username");
        return new Order(
                resultSet.getInt("id"),
                username
        );
    }
}
