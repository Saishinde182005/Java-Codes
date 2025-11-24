import java.util.*;
class Pro1{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the size of 1st Array : ");
		int m = sc.nextInt();

		System.out.println("Enter the size of 2nd array : ");
		int n = sc.nextInt();

		System.out.println("Enter sorted the element in 1st arr : ");
		int[] nums1 = new int[m+n];
		for(int i=0; i<m; i++){
			nums1[i]=sc.nextInt();
		}

		System.out.println("Enter sorted the element in 2nd arr : ");
		int[] nums2 = new int[n];
		for(int i=0; i<n; i++){
			nums2[i]=sc.nextInt();
		}

		int i=m-1, j=n-1, k=nums1.length-1;
		while(i >=0 && j >= 0){
			if(nums1[i] > nums2[j]){
				nums1[k]=nums1[i];
				i--;
			}else{
				nums1[k]=nums2[j];
				j--;
			}
			k--;
		}

		while(j>=0){
			nums1[k]=nums2[j];
			j--;
			k--;
		}

		System.out.println("Merged Array : ");
	        for(int x : nums1){
			System.out.print(x+" ");
		}
		System.out.println();
	}
}





