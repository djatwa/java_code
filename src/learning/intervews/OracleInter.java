package learning.intervews;

public class OracleInter {
    private static volatile  OracleInter oracleInter;
    private OracleInter(){}
    public static OracleInter getInstance(){
        if(oracleInter==null){
            synchronized (OracleInter.class){
                if(oracleInter==null){
                    oracleInter = new OracleInter();
                }
            }
        }
        return oracleInter;
    }
   /* public static void main(String[] args) {
        //employee whoes name=john and age=50 and country=us
        //[name=John, age=50, country=us]
        String str = "employee whoes name =  john and age=50 and country=us";

        Map<String,Long> result = Arrays.stream(str.split("\\s+"))
                .map(word->word.replaceAll("[^a-zA-Z]",""))
                .filter(i->!i.isEmpty())
                .collect(Collectors.toMap(
                       word->word,word->word.toLowerCase().chars()
                                .filter(
                                        ch->"aeiou".indexOf(ch)>=0).count(),(j1,j2)->j1,LinkedHashMap::new
                                ));
        System.out.println(result);
     *//*   String result = Arrays.stream(str.split("\\s+"))
                .collect(Collectors.joining(" ")).replaceAll(
                        "\\s*=\\s*","=");
        Map<String, String> res = Arrays.stream(result.split("\\s+"))
                .filter(i->i.contains("="))
                .map(s->s.split("=",2))
                .filter(arr->arr.length==2)
                .collect(Collectors.toMap(
                        arr->arr[0].trim(),
                        arr->arr[1].trim(),
                        (j1,j2)->j1,LinkedHashMap::new
                ));
        System.out.println(res);
       *//**//* Pattern pattern  = Pattern.compile("(\\w+)=(\\w+)");
        Matcher matcher = pattern.matcher(str);
        Map<String,String> stringStringMap = new LinkedHashMap<>();
        while (matcher.find()){
            stringStringMap.put(matcher.group(1), matcher.group(2));
        }
        System.out.println(stringStringMap);*//*
    }*/
}
