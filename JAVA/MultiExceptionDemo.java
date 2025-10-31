package JAVA;

public class MultiExceptionDemo {
    public static void main(String[] args) {

        System.out.println("Program started...");

        try {
            String str = null;
            System.out.println(str.length());  // NullPointerException

            int[] arr = new int[3];
            System.out.println(arr[5]);        // ArrayIndexOutOfBoundsException

        } catch (NullPointerException e) {
            System.out.println(" Null pointer encountered: " + e.getMessage());

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(" Array index issue: " + e.getMessage());

        } catch (Exception e) {  // catch-all fallback
            System.out.println("Some other exception: " + e.getMessage());

        } finally {
            System.out.println(" Finally block always executes — even if exception occurs.");
        }

        System.out.println("Program finished cleanly.");
    }
}
