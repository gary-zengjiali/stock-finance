package com.stock.financial.subscriber.service;

import com.stock.financial.dto.dc.StockQuery;
import com.stock.financial.subscriber.FinancialDataSubscriber;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberService {

    private final List<FinancialDataSubscriber<?>> subscribers;

    public SubscriberService(List<FinancialDataSubscriber<?>> subscribers) {
        this.subscribers = subscribers;
    }

    public void onSubscribers(StockQuery query) {
        subscribers.forEach(subscriber -> subscriber.onSubscribe(query));
    }
}
