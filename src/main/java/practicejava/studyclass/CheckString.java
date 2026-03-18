package practicejava.studyclass;

public class CheckString {
        public static void main(String[] args) {
            String str = "Characters";
            String display = "";
            for(int i = 0; i < str.length(); i++){
                char c = str.charAt(i);
                if(display.indexOf(c) == -1){
                    display = display + c;
                }
            }
            System.out.println(display);
        }
    }


