package practicejava.studyclass;

public class MinMaxArrayRow {
        public static void findMaxMinRow(int[][] table){
            for(int i = 0; i < table.length; i++){
                int max = table[i][0];
                int min = table[i][0];
                for(int j = 0; j < table[i].length; j++){
                    if(table[i][j] > max){
                        max = table[i][j];
                    }
                    if(table[i][j] < min){
                        min = table[i][j];
                    }
                }
                System.out.println("Row" + i + " Max: " + max + " Min: " + min);
            }
        }
        public static void main(String[] args) {
            int[][] table =
                    {{85, 90, 78, 92, 88}, {80, 82, 91, 87, 89},
                    {90, 88, 84, 91, 86}};
            findMaxMinRow(table);
        }
    }

