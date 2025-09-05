package ClassroomPrograms.Array.programs;

public class JaggedArray {

    public static void main(String[] args) {
        int[][] studentScores=new int[3][];

        //intitiate each row

        studentScores[0]=new int[3];
        studentScores[1]=new int[2];
        studentScores[2]=new int[1];

        studentScores[0][0]=60;
        studentScores[0][1]=80;
        studentScores[0][2]=90;

        studentScores[1][0]=100;
        studentScores[1][1]=90;

        studentScores[2][0]=99;

        System.out.println("Jagged Array ");

        for(int i=0;i<studentScores.length;i++)
        {
           // System.out.println("Student :" + i + " : ");
            for(int j=0;j<studentScores[i].length;j++)
            {
                System.out.print(studentScores[i][j] + " ");
            }
            System.out.println();
        }
    }
}
