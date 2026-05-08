package com.stock.financial.core.chain;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractCalculateChain implements CalculateChain {

    protected Logger log = LoggerFactory.getLogger(getClass());

    public abstract void execute(CalculateContext context);
}
