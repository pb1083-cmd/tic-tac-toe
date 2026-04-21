static int getUserSlot() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter a slot number (1-9): ");
    int slot = scanner.nextInt();

    return slot;
}