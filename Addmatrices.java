import java.util.Scanner;
class Addmatrices
{
    public static void main(String args[])
    {   int r1,c1,r2,c2,i,j;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of rows and columns of first matrix:");
        r1=sc.nextInt();
        c1=sc.nextInt();
        System.out.println("Enter the number of rows and columns of second matrix:");
        r2=sc.nextInt();
        c2=sc.nextInt();
        int a[][]=new int[r1][c1];
        int b[][]=new int[r2][c2];
        int c[][]=new int[r1][c1];
        System.out.println("Enter the elements of first matrix:");
        for(i=0;i<r1;i++)
        {
            for(j=0;j<c1;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the elements of second matrix:");
        for(i=0;i<r2;i++)
        {
            for(j=0;j<c2;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
        for(i=0;i<r1;i++)
        {
            for(j=0;j<c1;j++)
            {
                c[i][j]=a[i][j]+b[i][j];
            }
        }
        System.out.println("The first matrix is:");
        for(i=0;i<r1;i++)        {
            for(j=0;j<c1;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The second matrix is:");
        for(i=0;i<r2;i++)
        {
            for(j=0;j<c2;j++)
            {
                System.out.print(b[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The sum of the two matrices is:");
        for(i=0;i<r1;i++)
        {
            for(j=0;j<c1;j++)
            {
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The transpose of matrix is");
        for(i=0;i<c1;i++)
        {
            for(j=0;j<r1;j++)
            {
                System.out.print(a[j][i]+" ");
            }
            System.out.println();

        }

    }
}