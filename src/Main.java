public class Main {
    public static void main(String[] args) {

        Formatter formatter = new Formatter();

        assert formatter.formatDuration(0L).equals("now") : "assertion failed";
        assert formatter.formatDuration(3662L).equals("1 hour, 1 minute and 2 seconds") : "assertion failed";
        assert formatter.formatDuration(59L).equals("59 seconds") : "assertion failed";
        assert formatter.formatDuration(31536001L).equals("1 year and 1 second") : "assertion failed";
        assert formatter.formatDuration(61L).equals("1 minute and 1 second") : "assertion failed";
        assert formatter.formatDuration(62L).equals("1 minute and 2 seconds") : "assertion failed";
        assert formatter.formatDuration(130L).equals("2 minutes and 10 seconds") : "assertion failed";
        assert formatter.formatDuration(43234423432L).equals("1370 years, 348 days, 10 hours, 3 minutes and 52 seconds") : "assertion failed";
        assert formatter.formatDuration(4323542L).equals("50 days, 59 minutes and 2 seconds") : "assertion failed";
        assert formatter.formatDuration(7200L).equals("2 hours") : "assertion failed";

    }
}
