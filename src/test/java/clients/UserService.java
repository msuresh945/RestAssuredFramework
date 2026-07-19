package clients;

import io.restassured.response.Response;
import pojo.User;
import routes.Routes;

public class UserService extends BaseService {

    public Response getAllUsers() {
        return get(Routes.GET_USERS);
    }

    public Response getUserById(int id) {
        return get(Routes.GET_SINGLE_USER, id);
    }

    public Response createUser(User user) {
        return post(Routes.ADD_USER, user);
    }

    public Response updateUser(int id, User user) {
        return put(Routes.UPDATE_USER, user, id);
    }

    public Response deleteUser(int id) {
        return delete(Routes.DELETE_USER, id);
    }
}
