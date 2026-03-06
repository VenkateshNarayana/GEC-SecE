/*
Author : 
Date   :
To demonstrate the usage of switch case to calculate grade
90-100 - A+
80-90  - A
70-80  - B
60-70  - C
50-60  - D
40-50  - E
0-40   - F
*/
public class ClassGrades {
    public static void main(String[] args) {
        float totalMarks;
        totalMarks = 10;
        int checkGrade = (int) totalMarks / 10;
        switch (checkGrade) {
            case 9, 10: {
                System.out.println("A+");
                break;
            }
            case 8: {
                System.out.println("A");
                break;
            }
            case 7: {
                System.out.println("B");
                break;
            }
            case 6: {
                System.out.println("C");
                break;
            }
            case 5: {
                System.out.println("D");
                break;
            }
            case 4: {
                System.out.println("E");
                break;
            }
            default: {
                System.out.println("F");
                break;
            }
        }
        //Alternatively
        String grade = switch (checkGrade) {
            case 9, 10 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            case 4 -> "E";
            default -> "F";
        };
        System.out.println("Grade:" + grade);
    }
}
