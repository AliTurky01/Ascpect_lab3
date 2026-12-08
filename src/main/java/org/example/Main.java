import org.example.AppConfig;
import org.example.Service.AccountService;
import org.example.Service.OrderService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

void main()
{
    ApplicationContext context =  new AnnotationConfigApplicationContext(AppConfig.class);
//    OrderService orderService =  context.getBean(OrderService.class);
//    orderService.getOrder("1");
//    orderService.getOrder("1");

    AccountService accountService =  context.getBean(AccountService.class);
    System.out.println(accountService.getClass());
    accountService.transaction();
}
