package learning.interpractice;

public class PeerIslandsInte {
    public static void main(String[] args) {

//        Examples:
//        Hey. How are you?
//                Response: Hello, I am doing great.
//                How's the weather outside?
//        It's pleasant outside. You should take a walk.
//        It's rainging outside. Remember to take an umbrella
//        It's snowing outside. Feels Christmas-y!
//        Clean my room.
//                Room is cleaned. It looks tidy now. Job completed at <current time>
//        Add <any-item> to my shopping list.
//                <any-item> added to your shopping list.
//        Eg: Add Soap to my shopping list.
//        Soap added to your shopping list
//        - Read my shopping list.
//                - Here is your shopping list. Soap
//                - When the question does not match any of the above mentioned template,
//                it declines stating:
//        - Hmm. I don't know that

        // Input: MMMRMMR
       // Output: (2, 3) South
       // Input: LLMMRM
        //Output (-1, -2) West
        String[] dir = {"N","NE","E","SE",};
        String input = "LLMMRM";


        int[][] blockDirction = {{1,5},{1,2},{1,2}};
        int x= 0;
        int y=0;
        char direction = 'N';
        for(char com :input.toCharArray()){
            switch(com){
                case 'M':
                    switch (direction){
                        case 'N':
                            y++;
                            break;
                        case 'E':
                            x++;
                            break;
                        case 'S':
                            y--;
                            break;
                        case 'W':
                            x--;
                            break;
                    }
                    break;
                case 'R':
                    switch (direction){
                        case 'N':
                            direction = 'E';
                            break;
                        case 'E':
                            direction = 'S';
                            break;
                        case 'S':
                            direction = 'W';
                            break;
                        case 'W':
                            direction = 'N';
                            break;
                    }
                    break;
                case 'L':
                    switch (direction){
                        case 'N':
                            direction = 'W';
                            break;
                        case  'E':
                            direction = 'N';
                            break;
                        case 'S':
                            direction = 'E';
                            break;
                        case 'W':
                            direction = 'S';
                            break;
                    }
                    break;
            }
        }
        System.out.println("(" +x+","+y+ ","+direction+")");
    }
    //public static String getDirName(){

    //}
}
