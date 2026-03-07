package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Concrete factory that creates TradingAgent instances
 * based on type (Institutional/Retail) and style (Conservative/Aggressive).
 * Extends AbstractTradingAgentFactory (Abstract Factory pattern).
 */

public class TradingAgentFactory extends AbstractTradingAgentFactory {

    public TradingAgent createAgent(String type, String style, Trader t, StockExchange e, NewsBoard n) {

        ITradingStrategy strategy;

        if (style.equals("Conservative")) {

            strategy = new ConservativeStrategy(t, e);
        } else {
            strategy = new AggressiveStrategy(t, e);
        }

        TradingAgent agent;

        if (type.equals("Institutional")) {

            agent = new TradingAgentInstitutional(t, e, n, strategy);
        } else {


            agent = new TradingAgentRetail(t, e, n, strategy);
        }

        return agent;

    }


    
}
