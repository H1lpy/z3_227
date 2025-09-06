import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //                                                dddddddd
        //ZZZZZZZZZZZZZZZZZZZ                             d::::::d                                     iiii                             1111111
        //Z:::::::::::::::::Z                             d::::::d                                    i::::i                           1::::::1
        //Z:::::::::::::::::Z                             d::::::d                                     iiii                           1:::::::1
        //Z:::ZZZZZZZZ:::::Z                              d:::::d                                                                     111:::::1
        //ZZZZZ     Z:::::Z    aaaaaaaaaaaaa      ddddddddd:::::d   aaaaaaaaaaaaa  nnnn  nnnnnnnn    iiiiiii     eeeeeeeeeeee            1::::1
        //        Z:::::Z      a::::::::::::a   dd::::::::::::::d   a::::::::::::a n:::nn::::::::nn  i:::::i   ee::::::::::::ee          1::::1
        //       Z:::::Z       aaaaaaaaa:::::a d::::::::::::::::d   aaaaaaaaa:::::an::::::::::::::nn  i::::i  e::::::eeeee:::::ee        1::::1
        //      Z:::::Z                 a::::ad:::::::ddddd:::::d            a::::ann:::::::::::::::n i::::i e::::::e     e:::::e        1::::l
        //     Z:::::Z           aaaaaaa:::::ad::::::d    d:::::d     aaaaaaa:::::a  n:::::nnnn:::::n i::::i e:::::::eeeee::::::e        1::::l
        //    Z:::::Z          aa::::::::::::ad:::::d     d:::::d   aa::::::::::::a  n::::n    n::::n i::::i e:::::::::::::::::e         1::::l
        //   Z:::::Z          a::::aaaa::::::ad:::::d     d:::::d  a::::aaaa::::::a  n::::n    n::::n i::::i e::::::eeeeeeeeeee          1::::l
        //ZZZ:::::Z     ZZZZZa::::a    a:::::ad:::::d     d:::::d a::::a    a:::::a  n::::n    n::::n i::::i e:::::::e                   1::::l
        //Z::::::ZZZZZZZZ:::Za::::a    a:::::ad::::::ddddd::::::dda::::a    a:::::a  n::::n    n::::ni::::::ie::::::::e               111::::::111
        //Z:::::::::::::::::Za:::::aaaa::::::a d:::::::::::::::::da:::::aaaa::::::a  n::::n    n::::ni::::::i e::::::::eeeeeeee       1::::::::::1
        //Z:::::::::::::::::Z a::::::::::aa:::a d:::::::::ddd::::d a::::::::::aa:::a n::::n    n::::ni::::::i  ee:::::::::::::e       1::::::::::1
        //ZZZZZZZZZZZZZZZZZZZ  aaaaaaaaaa  aaaa  ddddddddd   ddddd  aaaaaaaaaa  aaaa nnnnnn    nnnnnniiiiiiii    eeeeeeeeeeeeee       111111111111
        List<Integer> speeds = new ArrayList<>(); // объявите список
        speeds.add(120);
        speeds.add(75);
        speeds.add(42);
        speeds.add(60);
        speeds.add(110);
        speeds.add(20);

        int sum = 0;
        for (int i = 0 ; i < speeds.size(); i++) {
            sum += speeds.get(i);  // сложите все значения в списке
        }

        int averageSpeed = sum / speeds.size(); // вычислите среднюю скорость
        System.out.println("Средняя скорость равна " + averageSpeed + " км/ч");
    }
}



























