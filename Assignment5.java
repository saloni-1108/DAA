// package DAA;

public class Assignment5 {

	static int n =4;
	public static void printSol(int board[][])
	{
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(board[i][j]==1)
					{
						System.out.print("Q");
					}
				else{
					System.out.print(".");
				}
			}System.out.println();
		}System.out.println();
	}
	
	public static boolean isSafe(int board[][],int row,int col)
	{
		for(int i=0;i<col;i++)
		{
			if(board[row][i]==1) {
				return false;
			}
		}
		for(int i=row,j=col;i>=0 && j>=0;i--,j--)
		{
			if(board[i][j]==1) {
				return false;
			}
		}
		for(int i=row,j=col;i<n && j>=0;i++,j--)
		{
			if(board[i][j]==1)
			{
				return false;
			}
			
		}
		return true;
		
	}
	
	public static boolean findSol(int board[][],int col)
	{
		if(col>=n)
		{
			printSol(board);
			return true;
		}
		
		boolean found=false;
		for(int i=0;i<n;i++)
		{
			if(isSafe(board,i,col))
			{
				board[i][col]=1;
				found=findSol(board,col+1)||found;
				board[i][col]=0;
			}
		}
		return found;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int[][] board = new int[n][n];

        

        if (!findSol(board, 0))
            System.out.println("No solution exists");
    }

	}


