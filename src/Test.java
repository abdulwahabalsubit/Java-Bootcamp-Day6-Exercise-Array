void main() {
/* 1.Write a Java program to test if the first and the last element of an array of integers are same.
The length of the array must be greater than or equal to 2
Test Data:
array = 50, -20, 0, 30, 40, 60, 10
Sample Output: false */

    int[] array = {50, -20, 0, 30, 40, 60, 10};
    System.out.println();
    System.out.println("test if the first and the last element are same");
    System.out.println(array[0] == array[array.length - 1]);
    if (array.length < 2)
        System.out.println("The length of the array must be greater than or equal to 2");

}
