public class StockTicker {
    private String symbol;
    private double price;
    private PortfolioDashboard dashboard;
    private PriceAlertService alertService;
    private TradingBot tradingBot;

    public StockTicker(String symbol, PortfolioDashboard dashboard, PriceAlertService alertService, TradingBot tradingBot) {
        this.symbol = symbol;
        this.dashboard = dashboard;
        this.alertService = alertService;
        this.tradingBot = tradingBot;
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
        dashboard.update(symbol, newPrice);
        alertService.update(symbol, newPrice);
        tradingBot.update(symbol, newPrice);
    }
}
