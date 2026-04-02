package pack;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Random;

@Controller
public class Hello {
    @GetMapping("/")
    public String home() {
        //System.out.println("01");
        return "home";
    }
    @Autowired
    private KafkaTemplate<String, String> kt;

    int count = 0;
    @GetMapping("/t1")
    public String t1() {
        System.out.println(kt.hashCode());
        kt.send("topic01", "호랑이" + count++);
        return "redirect:/";
    }

    @Autowired
    private KafkaTemplate<String, Person> pt;
    @GetMapping("/t2")
    public String t2() {
        System.out.println(pt.hashCode());
        pt.send("topic02", new Person("독수리", count++));
        return "redirect:/";
    }

    @Autowired
    private KafkaTemplate<String, OrderRequest> orderT;
    @GetMapping("/t3")
    public String t3() {
        System.out.println(orderT.hashCode());
        orderT.send(
                "order-topic",
                new OrderRequest(new Random().nextLong(10000), "상품명", count++ )
        );
        return "redirect:/";
    }
}