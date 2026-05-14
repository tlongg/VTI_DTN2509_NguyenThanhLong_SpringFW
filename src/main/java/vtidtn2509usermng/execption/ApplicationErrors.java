package vtidtn2509usermng.execption;

public class ApplicationErrors {
    public static ApplicationException USER_USERNAME_EXISTS = new ApplicationException(400001, 400, "Username already exists");
    public static ApplicationException USER_PASSWORD_NOT_EMPTY = new ApplicationException(400002, 400, "Password not empty");
    public static ApplicationException DEPARTMENTS_INVALID_DATE_RANGE = new ApplicationException(400002, 400, "created_from must be on or before created_to");
    public static ApplicationException DEPARTMENTS_DEPARTMENT_NOT_FOUND = new ApplicationException(404001, 404, "Department not found");
    public static ApplicationException USERS_USER_NOT_FOUND = new ApplicationException(404002, 404, "User not found");
}
