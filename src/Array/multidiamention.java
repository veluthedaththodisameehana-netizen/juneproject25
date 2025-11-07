package Array;

public class multidiamention {

	public static void main(String[] args) {
		int arr[][]=new int [3][3];
		arr [0][0]=10;
		arr [0][1]=20;
		arr [0][2]=30;
		
		arr [1][0]=40;
		arr [1][1]=50;
		arr [1][0]=60;
		
		arr [2][0]=70;
		arr [2][1]=80;
		arr [2][2]=90;
		
		for(int i=0; i<3; i++) {
			for(int j=0;j<3;j++) {
				System.out.println(a[i][j]+" ");
			}
			System.out.println();
		}
		//declaration with initilization
		
		int a[][]= {{1,2,3},{1,2,3}};
		System.out.println(a[1][2]);
		for(int i=0; i<2; i++) {
			for(int j=0; j<2; j++) {
				System.out.println(a[i][j]+" ");
				
			}
			
		}
		// TODO Auto-generated method stub

	}

}
