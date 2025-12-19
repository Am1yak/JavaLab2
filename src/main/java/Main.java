public class Main {
    public static void main(String[] args) {
        System.out.println("Lab2");
        System.out.println("c3: " + (15 % 3));
        System.out.println("c17: " + (15 % 17));

        String text = "Comment accessed from another classified source.\n" +
                "In the future, you may want to think carefully about how you handle Lappland.\n" +
                "She's a lone wolf who's been hurt. She's lost her family and will never truly be a part of another one.\n" +
                "You don't need to know what's been keeping her alive till now, and you can try to heal her wounds, but remember this. Madness can never be healed.\n" +
                "Nothing in her past should happen again.\n" +
                "If you still decide to keep her around, you'll ultimately be faced with a choice. Maybe you're not yet mentally ready to fight her.\n" +
                "So please, listen to my advice again: For your sake and the sake of those you care about, do choose wisely.";

        System.out.println("Starting text: " + text);

        System.out.println("Changed text: " +
                StringService.changeByLength(text,
                        "PRIME",
                        3));
    }
}
