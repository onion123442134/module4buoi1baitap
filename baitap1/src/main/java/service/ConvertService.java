package service;

import model.Currency;

public interface ConvertService {
    Currency convert(double rate, double usd);
}
