
import javax.enterprise.inject.Produces;
import org.jboss.logging.annotations.Producer;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author l3gix
 */
public class WelcomeProducer 
{
    
    @Produces
    @LowerCase
    public String produceLowercase()
    {
        return "hello word";
    }
    
    @Produces
    @UpperCase
    public String produceUpperCase()
    {
        return "HELLO WORD";
    }
    
}
