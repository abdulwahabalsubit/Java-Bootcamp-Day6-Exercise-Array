void main() {

/*
6. Write a program that test the equality of two arrays.
[2,3,6,6,4] [2,3,6,6,4]
Sample Output: true
 */


    int firstArray[] = {2, 3, 6, 6, 4};
    int secodArray[] = {2, 3, 6, 6, 4};
    boolean checkSize;
    boolean checkIsEqual = false;

    for (int i = 0; i < firstArray.length; i++) {
        if (firstArray[i] != secodArray[i]) {
            checkIsEqual = false;
            break;
        } else
            checkIsEqual = true;
    }
    if (checkIsEqual)
        System.out.println("Sample Output: true");
    else
        System.out.println("Sample Output: false");
}
