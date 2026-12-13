package edu.cwi;

import io.javalin.http.Context;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import edu.cwi.data.User;
import edu.cwi.data.Order;
import edu.cwi.data.OrderMapper;
import edu.cwi.data.UserMapper;
import edu.cwi.data.MyBatisConfig;

public class AuthController {

    public static void authenticate(Context ctx) {

        UsersController usersController = new UsersController();

        String username = ctx.formParam("username");
        String password = ctx.formParam("password");

        User user = usersController.authenticateUser(ctx, username, password);

        if (user != null) {

            ctx.cookieStore().set("user-id", user.getUserId());
            ctx.cookieStore().set("user-role", user.getRole());

            if (user.getRole() == User.Role.ADMIN) {
                ctx.redirect("/admin");

            } else if (user.getRole() == User.Role.CUSTOMER) {

                try (SqlSession session = MyBatisConfig
                        .getSqlSessionFactory().openSession()) {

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

            } else {
                ctx.cookieStore().clear();
                ctx.redirect("/unauthorized.html");
            }

        } else {
            ctx.cookieStore().clear();
            ctx.redirect("/unauthorized.html");
        }
    }

    public static void logout(Context ctx) {
        ctx.cookieStore().clear();
        ctx.redirect("/");
    }

    public static User getAuthenticatedUser(Context ctx, SqlSession session) {

        Integer userId = ctx.cookieStore().get("user-id");

        if (userId == null) {
            return null;
        }

        UserMapper userMapper = session.getMapper(UserMapper.class);

        return userMapper.getById(userId);
    }

}
