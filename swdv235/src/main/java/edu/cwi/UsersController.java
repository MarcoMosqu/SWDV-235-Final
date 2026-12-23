package edu.cwi;


import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.mindrot.jbcrypt.BCrypt;

import edu.cwi.data.MyBatisConfig;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.User;
import edu.cwi.data.Order;
import edu.cwi.data.UserMapper;

import io.javalin.apibuilder.CrudHandler;
import io.javalin.http.Context;

public class UsersController implements CrudHandler {

    @Override
    public void getAll(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            ctx.json(mapper.getAllUsers());
        }
    }

    @Override
    public void getOne(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            ctx.json(mapper.getById(Integer.parseInt(resourceId)));
        }
    }

    @Override
    public void create(Context ctx) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper userMapper = session.getMapper(UserMapper.class);

            // deserialize the body json
            User user = ctx.bodyAsClass(User.class);
            user.setRole(User.Role.CUSTOMER);

            if (userMapper.getByUsername(user.getUsername()) != null) {
                ctx.status(409).json(Map.of(
                        "error", "Username already exists"));
                return;
            }

            if (userMapper.getByEmail(user.getEmail()) != null) {
                ctx.status(409).json(Map.of(
                        "error", "Email already exists"));
                return;
            }

            // hash the user password
            String hashedPassword = BCrypt.hashpw(
                    user.getPassword(),
                    BCrypt.gensalt());

            user.setPassword(hashedPassword);

            userMapper.insert(user);

            session.commit();

            ctx.status(201).json(Map.of(
                    "message", "User created successfully"));
        }
    }

    @Override
    public void update(Context ctx, String resourceId) {

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            // Retrieve existing user
            User existingUser = mapper.getById(Integer.parseInt(resourceId));

            if (existingUser == null) {
                ctx.status(404).result("User not found.");
                return;
            }

            // Retrieve updated information
            User updatedUser = ctx.bodyAsClass(User.class);

            // Update editable fields
            existingUser.setFirstName(updatedUser.getFirstName());
            existingUser.setLastName(updatedUser.getLastName());
            existingUser.setUsername(updatedUser.getUsername());
            existingUser.setEmail(updatedUser.getEmail());

            // Update database
            int rowsUpdated = mapper.update(existingUser);

            if (rowsUpdated == 0) {
                ctx.status(404).result("User was not updated.");
                return;
            }

            session.commit();

            ctx.json(existingUser);

        } catch (org.apache.ibatis.exceptions.PersistenceException e) {

            e.printStackTrace();

            String errorMessage = e.getMessage();

            if (errorMessage != null && errorMessage.contains("Duplicate entry")) {

                ctx.status(409).result(
                        "Username or email is already being used.");

            } else {

                ctx.status(500).result("Unable to update user.");
            }
        }
    }

    @Override
    public void delete(Context ctx, String resourceId) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            mapper.delete(Integer.parseInt(resourceId));
            session.commit();
            ctx.json(Map.of("id", resourceId, "deleted", true));
        }
    }

    public User authenticateUser(Context ctx, String username, String password) {
        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.getByUsername(username);

            if (user != null) {

                if (BCrypt.checkpw(password, user.getPassword())) {
                    return user;
                }

            }

            return null;
        }
    }

    public void account(Context ctx) {

        try (SqlSession session = MyBatisConfig
                .getSqlSessionFactory().openSession()) {

            User user = AuthController.getAuthenticatedUser(ctx, session);

            if (user == null) {
                ctx.redirect("/");
                return;
            }

            OrderMapper orderMapper = session.getMapper(OrderMapper.class);

            List<Order> orders = orderMapper.getByUserId(user.getUserId());

            String currentOrderNumber = orders.isEmpty()
                    ? ""
                    : String.valueOf(orders.get(0).getOrderId());

            ctx.render("jte/account.jte", Map.of(
                    "user", user,
                    "orders", orders,
                    "currentOrderNumber", currentOrderNumber));
        }
    }

    public void editAccount(Context ctx) {

        try (SqlSession session = MyBatisConfig.getSqlSessionFactory().openSession()) {

            UserMapper mapper = session.getMapper(UserMapper.class);

            // Retrieve authenticated user ID
            Object userIdValue = ctx.cookieStore().get("user-id");

            if (userIdValue == null) {
                ctx.status(401).result("Please log in.");
                return;
            }

            int userId = Integer.parseInt(userIdValue.toString());

            // Retrieve user from database
            User user = mapper.getById(userId);

            if (user == null) {
                ctx.status(404).result("User not found.");
                return;
            }

            // Render edit account page
            ctx.render("jte/editAccount.jte", Map.of("user", user));

        }
    }

}