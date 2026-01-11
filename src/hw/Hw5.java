package hw;


public class Hw5 {

    public static void main(String[] args) {
        System.out.println(snakeToCamel("asv_fgh_iop"));
        System.out.println(snakeToCamel("_asv_fgh_iop"));
        System.out.println(snakeToCamel("ASV_FGH_IOP_"));
    }

    public static String snakeToCamel(String s) {
        s = s.toLowerCase(); // всё в нижний регистр

        StringBuilder result = new StringBuilder();//собираем итоговую camelCase строку

        StringBuilder part = new StringBuilder();// временное хранилище

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '_' || c == ' ') {
                if (part.length() > 0) {//если в part что-то есть, слово закончилось
                    if (result.length() == 0) {
                        result.append(part);
                    } else {
                        result.append(Character.toUpperCase(part.charAt(0)))
                                .append(part.substring(1));
                    }
                    part.delete(0, part.length());
                }
            } else {
                part.append(c);
            }
        }

        if (part.length() > 0) {
            if (result.length() == 0) {
                result.append(part);
            } else {
                result.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1));
            }
        }

        return result.toString();
    }
}
