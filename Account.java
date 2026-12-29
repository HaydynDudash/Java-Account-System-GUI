public class Account
{
    private String name;
    private String email;
    private String password;
    private String securityAnswer;

    public Account()
    {
        name = "";
        email = "";
        password = "";
        securityAnswer = "";
    }
    public String getName()
    {
        return name;
    }
    public String getEmail()
    {
        return email;
    }
    public String getPassword()
    {
        return password;
    }
    public String getSecurityAnswer()
    {
        return securityAnswer;
    }
    public void setName(String name)
    {
        this.name = name;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public void setSecurityAnswer(String securityAnswer)
    {
        this.securityAnswer = securityAnswer;
    }
}