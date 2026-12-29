package org.example.daos;

import org.example.exceptions.DaoException;
import org.example.models.Product;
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
public class ProductDao {
    private final JdbcTemplate jdbcTemplate;

    public ProductDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    public List<Product> getAll(){
        return jdbcTemplate.query("SELECT * FROM products ORDER BY id;", this::mapToProduct);
    }

    public Product getById(int id){
        try{
            return jdbcTemplate.queryForObject("SELECT * FROM products WHERE id=?;", this::mapToProduct, id);
        } catch(EmptyResultDataAccessException e){
            return null;
        }
    }

    public Product create(Product product){
        //id, name, price
        String sql = "INSERT INTO products (name, price) VALUES (?, ?);";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        try {
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, product.getName());
                ps.setBigDecimal(2, product.getPrice());
                return ps;
            }, keyHolder);

            if(keyHolder.getKey() != null){
                return getById(keyHolder.getKey().intValue());
            }
            else{
                throw new DaoException("Failed to create product.");
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to create product.");
        }
    }

    public Product update(Product product){
        //id, name, price
        String sql = "UPDATE products SET name=?, price=? WHERE id=?;";
        int rowsAffected =  jdbcTemplate.update(sql, product.getName(), product.getPrice(), product.getId());
        if (rowsAffected == 0){
            throw new DaoException("Zero rows affected, expected at least one.");
        }
        else {
            return getById(product.getId());
        }
    }

    public int delete(int id){
        String sql = "DELETE FROM products WHERE id=?;";
        return jdbcTemplate.update(sql, id);
    }

    private Product mapToProduct(ResultSet resultSet, int rowNumber) throws SQLException {
        String name = resultSet.getString("name");
        return new Product(
                resultSet.getInt("id"),
                name,
                resultSet.getBigDecimal("price")
        );
    }
}
