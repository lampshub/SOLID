import messaging.*;
import service.UserManagementService;

public class Main {
    public static void main(String[] args) {
//        UserManagementService userManagementService = new UserManagementService(new DecoratorService(new KaKaoService()));
        UserManagementService userManagementService = new UserManagementService(
                new CompositeSender(
                    new KaKaoService(), new SlackService(), new EmailService()
                )
        );

        userManagementService.registerUser("hanwha@hanwha.com", "hanwha123");
    }
}
