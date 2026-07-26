package Intro.com;

public class Sort {
    public static void main(String[]args){
        boolean isSorted=true;
        int arr[]={5,3,65,42,32,25,};
        for(int i=0;i<arr.length;i++){
            if(arr[i]>arr[i+1]){
                isSorted=false;
                break;
            }
        }
        if(isSorted) {
            System.out.println(" the array is sorted");
        }
            else {
                System.out.println(" the array is not sorted");
            }
        }
    }

