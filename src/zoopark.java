import java.util.ArrayList;
import java.util.List;

public class zoopark {
    public static void main(String[] args) {
        //
        //                                                dddddddd
        //ZZZZZZZZZZZZZZZZZZZ                             d::::::d                                     iiii                            222222222222222
        //Z:::::::::::::::::Z                             d::::::d                                    i::::i                          2:::::::::::::::22
        //Z:::::::::::::::::Z                             d::::::d                                     iiii                           2::::::222222:::::2
        //Z:::ZZZZZZZZ:::::Z                              d:::::d                                                                     2222222     2:::::2
        //ZZZZZ     Z:::::Z    aaaaaaaaaaaaa      ddddddddd:::::d   aaaaaaaaaaaaa  nnnn  nnnnnnnn    iiiiiii     eeeeeeeeeeee                     2:::::2
        //        Z:::::Z      a::::::::::::a   dd::::::::::::::d   a::::::::::::a n:::nn::::::::nn  i:::::i   ee::::::::::::ee                   2:::::2
        //       Z:::::Z       aaaaaaaaa:::::a d::::::::::::::::d   aaaaaaaaa:::::an::::::::::::::nn  i::::i  e::::::eeeee:::::ee              2222::::2
        //      Z:::::Z                 a::::ad:::::::ddddd:::::d            a::::ann:::::::::::::::n i::::i e::::::e     e:::::e         22222::::::22
        //     Z:::::Z           aaaaaaa:::::ad::::::d    d:::::d     aaaaaaa:::::a  n:::::nnnn:::::n i::::i e:::::::eeeee::::::e       22::::::::222
        //    Z:::::Z          aa::::::::::::ad:::::d     d:::::d   aa::::::::::::a  n::::n    n::::n i::::i e:::::::::::::::::e       2:::::22222
        //   Z:::::Z          a::::aaaa::::::ad:::::d     d:::::d  a::::aaaa::::::a  n::::n    n::::n i::::i e::::::eeeeeeeeeee       2:::::2
        //ZZZ:::::Z     ZZZZZa::::a    a:::::ad:::::d     d:::::d a::::a    a:::::a  n::::n    n::::n i::::i e:::::::e                2:::::2
        //Z::::::ZZZZZZZZ:::Za::::a    a:::::ad::::::ddddd::::::dda::::a    a:::::a  n::::n    n::::ni::::::ie::::::::e               2:::::2       222222
        //Z:::::::::::::::::Za:::::aaaa::::::a d:::::::::::::::::da:::::aaaa::::::a  n::::n    n::::ni::::::i e::::::::eeeeeeee       2::::::2222222:::::2
        //Z:::::::::::::::::Z a::::::::::aa:::a d:::::::::ddd::::d a::::::::::aa:::a n::::n    n::::ni::::::i  ee:::::::::::::e       2::::::::::::::::::2
        //ZZZZZZZZZZZZZZZZZZZ  aaaaaaaaaa  aaaa  ddddddddd   ddddd  aaaaaaaaaa  aaaa nnnnnn    nnnnnniiiiiiii    eeeeeeeeeeeeee       22222222222222222222
        List<String> animal = new ArrayList<>();
        animal.add("Шиншилла");
        animal.add("Крокодил");
        animal.add("Лев");
        animal.add("Медведь");
        animal.add("Слон");
        List<String> rasp = new ArrayList<>();
        int[] order = {1, 4, 0, 2, 3};
        rasp.add("9:00");
        rasp.add("10:00");
        rasp.add("11:00");
        rasp.add("12:00");
        rasp.add("13:00");
        System.out.println("Сегодня в зоопарке можно увидеть кормления " + animal.size() + " животных.");
        for(int i = 0; i < animal.size(); i++){
            System.out.println(animal.get(i));
        }
        System.out.println("Расписание кормлений:");
        for(int i = 0; i < order.length; i++){
            System.out.println("В " + rasp.get(i) + " - " + animal.get(order[i]));
        }
    }
}
