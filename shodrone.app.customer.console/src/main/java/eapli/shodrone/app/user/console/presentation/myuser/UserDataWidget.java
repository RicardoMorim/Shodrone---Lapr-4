package eapli.shodrone.app.user.console.presentation.myuser;

import eapli.framework.io.util.Console;

/**
 * widget for reading user data Jorge Santos ajs@isp.ipp.pt
 */
class UserDataWidget {

    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String email;

    /**
     * Show.
     */
    public void show() {
        this.username = Console.readLine("Username");
        this.password = Console.readLine("Password");
        this.firstName = Console.readLine("First Name");
        this.lastName = Console.readLine("Last Name");
        this.email = Console.readLine("E-Mail");
    }

    /**
     * Username string.
     *
     * @return the string
     */
    public String username() {
        return this.username;
    }

    /**
     * Password string.
     *
     * @return the string
     */
    public String password() {
        return this.password;
    }

    /**
     * First name string.
     *
     * @return the string
     */
    public String firstName() {
        return this.firstName;
    }

    /**
     * Last name string.
     *
     * @return the string
     */
    public String lastName() {
        return this.lastName;
    }

    /**
     * Email string.
     *
     * @return the string
     */
    public String email() {
        return this.email;
    }
}



