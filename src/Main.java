//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter your text: ");
    String text = sc.nextLine();

    StringBuffer sb = new StringBuffer(text);
    sb.reverse();

    if (text.equals(sb.toString())) {
        text = text.toUpperCase();
        System.out.println("Your text is the same POLINDROME:  " + text);
    } else {
        text = text.toLowerCase();
        System.out.println("Your text is not the same POLINDROME: " + text);
    }

    sc.close();

}
