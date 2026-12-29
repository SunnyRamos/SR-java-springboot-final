package org.example.daos;

import org.example.exceptions.DaoException;
import org.example.models.OrderItem;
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

/**
 * Data access object for order items.
 *
 * @author Susan Ramos
 */
@Component
public class OrderItemDao {
    /**
     * The JDBC template for querying the database.
     */
    private final JdbcTemplate jdbcTemplate;

    /**
     * Creates a new order item data access object.
     *
     * @param dataSource The data source for the DAO.
     */
    public OrderItemDao(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    /**
     * Gets all order items.
     *
     * @return List of OrderItem
     */
    public List<OrderItem> getAll(){
        return jdbcTemplate.query("SELECT * FROM order_items ORDER BY id;", this::mapToOrderItem);
    }

    /**
     * Gets an order item by ID.
     *
     * @param id The ID of the order item.
     * @return OrderItem
     */
    public OrderItem getById(int id){
        try{
            return jdbcTemplate.queryForObject("SELECT * FROM order_items WHERE id=?;", this::mapToOrderItem, id);
        } catch(EmptyResultDataAccessException e){
            return null;
        }
    }

    /**
     * Creates a new order item.
     *
     * @param orderItem The order item to create.
     * @return OrderItem The created order item.
     */
    public OrderItem create(OrderItem orderItem){
        //id, orderId, productId, quantity
        String sql = "INSERT INTO order_items (order_id, product_id, quantity) VALUES (?, ?, ?);";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        try {
            jdbcTemplate.update(connection -> {
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setInt(1, orderItem.getOrderId());
                ps.setInt(2, orderItem.getProductId());
                ps.setInt(3, orderItem.getQuantity());
                return ps;
            }, keyHolder);

            if(keyHolder.getKey() != null){
                return getById(keyHolder.getKey().intValue());
            }
            else{
                throw new DaoException("Failed to create order_item.");
            }
        } catch (DataAccessException e) {
            throw new DaoException("Failed to create order_item.");
        }
    }

    /**
     * Updates an existing order item.
     *
     * @param orderItem The order item to update.
     * @return OrderItem The updated order item.
     */
    public OrderItem update(OrderItem orderItem){
        //id, orderId, productId, quantity
        String sql = "UPDATE order_items SET order_id=?, product_id=?, quantity=? WHERE id=?;";
        int rowsAffected =  jdbcTemplate.update(sql, orderItem.getOrderId(), orderItem.getProductId(), orderItem.getQuantity(), orderItem.getId());
        if (rowsAffected == 0){
            throw new DaoException("Zero rows affected, expected at least one.");
        }
        else {
            return getById(orderItem.getId());
        }

    }

    /**
     * Deletes an order item.
     *
     * @param id The ID of the order item.
     * @return int The number of rows affected.
     */
    public int delete(int id){
        String sql = "DELETE FROM order_items WHERE id=?;";
        return jdbcTemplate.update(sql, id);
    }

    /**
     * Maps a row in the ResultSet to an OrderItem object.
     *
     * @param resultSet The result set to map.
     * @param rowNumber The row number.
     * @return OrderItem The order item object.
     * @throws SQLException If an error occurs while mapping the result set.
     */
    private OrderItem mapToOrderItem(ResultSet resultSet, int rowNumber) throws SQLException {
        return new OrderItem(
                resultSet.getInt("id"),
                resultSet.getInt("order_id"),
                resultSet.getInt("product_id"),
                resultSet.getInt("quantity")
        );
    }
}
