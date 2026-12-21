public class Problem_103 {

  int sum;

  // first constructor
  Problem_103() {
    // calling the second constructor
    this(5, 2);
  }

  // second constructor
  Problem_103(int arg1, int arg2) {
    // add two value
    this.sum = arg1 + arg2;
  }

  void display() {
    System.out.println("Sum is: " + sum);
  }

  // Problem_103 class
  public static void Problem_103(String[] args) {

    // call the first constructor
    Problem_103 obj = new Problem_103();

    // call display method
    obj.display();
  }
}
