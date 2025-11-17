package service;

import model.Currency;
import org.springframework.stereotype.Service;

@Service
public class ConvertServiceImpl implements ConvertService {

    @Override
    public Currency convert(double rate, double usd) {
        return new Currency(rate, usd);
    }
}
