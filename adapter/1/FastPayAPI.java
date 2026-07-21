public class FastPayAPI implements FastPayInterface {
    private final String apiToken;

    public FastPayAPI(String apiToken) {
        this.apiToken = apiToken;
    }

    public void makeTransaction(String token, int cents) {
        System.out.println("FastPay transaction of " + cents + " cents using token " + token);
    }
}
