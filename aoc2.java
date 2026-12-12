import java.util.HashMap;

class Main {
    static String input = "ooboyyvrobrvrbyrbovvorvvryyovvvbyroyooorbvrvvvyobbbbvoobyooyoyvovovbovyrbyrbyoyvroooboobooovovyoorooryovbvyorrvyrvyybbbyboyvvooovybrbyobbybovvrvvroyvbyrryvvyboyyyvyobvrooorryroyrbovrorrorvovobvooyvobyoryyrboyvbyrvyvbvrbybvovoyyyvoorroryrrvvoyryvoyyryvbyvrvobyobbvbovrvroyyoovvvboyoyvvorobvyoobyoyovovbovrbrbyyvvvvbovbbvrrbovvyovyoorrobbvvvryrvvoooooobovvrrvyboobyobrbvrrvrbovryrvborybyvyroovvvrovbybyryoyooorroybyooyyvoyoroooovyvvybvrobvobyvbvoybbboyvbbboybrvryrybooyryrvobrryybvobvyobobvovbbvbvoyovryvooybvbooboovyrroovoyybyyvvyrovobyoobovrbvyoorovbooboroybyvrbbyrobyybyrbobvvooobovbooobrbovorvyrbrbbvooovyyooovvrbrovybvoyvroryborovoroovbbvvobrrybvrobvvrrrobvoobvobovvroyrobvbovoovoyrovoboovyoovrybobrrooyovvrboryrooyyvyrobbovvboorvvrrooyyrvryvbbvbrroyryyyoovyoyyvvboyoybobyvrooyvvoyobooybybvbvoovbbrvyyorybobrvvoyvbrrybvbyobroyvrooyybbrvvbrovyybyvbovoovvbrbyvroovryrbbrbybyyorvoyryrbrorvvyyyrvryvboyoyyyoyvvvbvrvorboooyyvrbrbybyvbovoyryyvorrybvvbovobvbrvyrvoryryyvoovbvyoorrrbbryvvvrovobrvbvrorvbbobyryorvvryvvryoovvbrbvrorbrroyorrbvyvoyrrobrbbobyybboobyoovyvoobrbovyyyrroovyoyrvbr";

    static String pattern = "roygbvroygbv";

    public static void main(String[] args) {
        System.out.println(func(input));
        System.out.println(func(rearrange(input)));
    }

    static int func(String str) {
        int total = 0;
        // Start at r
        int currentIndex = 0;

        for (int i = 0; i < str.length(); i++) {
            int distance = 1;

            for (int j = currentIndex + 1; j < pattern.length(); j++) {
                if (str.charAt(i) == pattern.charAt(j)) {
                    currentIndex = j > 6 ? j - 6 : j;
                    break;
                } else {
                    distance++;
                }
            }

            total += distance;
        }

        return total;
    }

    static String rearrange(String str) {
        String output = "";
        String shortPattern = "rvbgyo";
        HashMap<Character, Integer> map = new HashMap<>();
        map.put('r', 0);
        map.put('o', 0);
        map.put('y', 0);
        map.put('g', 0);
        map.put('b', 0);
        map.put('v', 0);


        for (int i = 0; i < str.length(); i++) {
            map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
        }

        for (int i = 0; i < shortPattern.length(); i++) {
            while (map.get(shortPattern.charAt(i)) > 0) {
                output = output + shortPattern.charAt(i);
                map.put(shortPattern.charAt(i), map.get(shortPattern.charAt(i)) - 1);
            }
        }

        return output;
    }

    static String constructOptimalPattern() {
        String[] removed = {};

        for (int i = 0; i < 6; i++) {

        }
    }
}
