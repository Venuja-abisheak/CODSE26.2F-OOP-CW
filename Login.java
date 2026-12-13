public class Login 
{
    private String username, password;

    public Login(String un, String psw)
    {
        this.username = un;
        this.password = psw;
    }

    public boolean validate()
    {
        if (username != null && password != null &&
            username.equals("admin") && password.equals("admin123")) 
        {
            return true;
        } 
        else
        {
            return false;
        }
    }
}