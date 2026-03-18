package practicejava.studyclass;

public class FileWord {
        public static void main(String[] args) {
            String param = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.";
            String[] words = param.split(" ");
            for(String w : words){
                if(w.contains("it")){
                    System.out.println(w);
                }
            }
        }
    }


