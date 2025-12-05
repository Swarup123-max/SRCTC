package ticket.booking.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;

import java.io.File;
import java.util.List;

public class UserBookingService
{
    private User user   ;
    private List<User> userList;
    private static final String USERS_PATH="D:\\projects\\SRCTC\\app\\src\\main\\java\\ticket\\booking\\LocalDb\\user.json";
    private ObjectMapper mapper = new ObjectMapper();



    public UserBookingService(User user)
    {
        this.user = user;
        File users  = new File(USERS_PATH);
    }
}
