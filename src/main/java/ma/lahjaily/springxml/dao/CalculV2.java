package ma.lahjaily.springxml.dao;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("cal2")
@Primary
public class CalculV2 implements ICalcul {
    @Override
    public double getValue(){
        double d=150;
        return d;
    }
}
