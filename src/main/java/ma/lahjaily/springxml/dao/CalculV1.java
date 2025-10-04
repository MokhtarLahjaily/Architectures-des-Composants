package ma.lahjaily.springxml.dao;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component("cal1")
@Primary
public class CalculV1 implements ICalcul{
    @Override
    public double getValue(){
        double d=100;
        return d;
    }
}
