
import javax.inject.Inject;



public class WelcomeBean implements Welcome {

    @Inject
    @LowerCase
    private String lowercase;

    @Inject
    @UpperCase
    private String uppercase;

    @Override
    public String getWelcomeMessageLowercase() {
        return lowercase;
    }

    @Override
    public String getWelcomeMessageUppercase() {
        return uppercase;
    }

}