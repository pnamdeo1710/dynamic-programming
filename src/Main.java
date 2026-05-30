//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    int n = 10; // this can be any integer
    int a = 0;
    int b = 1;
    int c = n == 0 ? 0 : 1;
    for (int i = 2; i <= n; i++) {
        c = a+b;
        a = b;
        b = c;
    }

    IO.print(c);
}
