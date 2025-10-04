package ma.lahjaily.springxml.metier;

import ma.lahjaily.springxml.dao.ICalcul;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Gestion implements IGestion{
    @Autowired
    @Qualifier("cal1")
    private ICalcul cal;

    public void setCal(ICalcul cal) {
        this.cal = cal;
    }

    @Override
    public double calcul(){
        return cal.getValue()*10;
    }
}
