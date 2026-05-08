package com.stock.financial.handler;

import java.util.List;

import org.springframework.stereotype.Component;

import com.stock.financial.core.chain.CalculateChain;
import com.stock.financial.core.chain.CalculateContext;
import com.stock.financial.core.chain.CalculatePluginChain;

@Component
public class DefaultCalculatePluginChain implements CalculatePluginChain {

    private final List<CalculateChain> chains;

    public DefaultCalculatePluginChain(List<CalculateChain> chains){
        this.chains = chains;
    }

    @Override
    public void execute(CalculateContext context) {
        for (CalculateChain chain : chains) {
            chain.execute(context);
        }
    }
}
