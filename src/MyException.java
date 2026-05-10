public class MyException extends Exception{
    /// просто добавили свой текст, вызовом конструктора класса Throwable
    public MyException(String message){
        super(message);
    }

    /// просто добавили еще возможность указать исходное исключение, также вызовом конструктора класса Throwable
    public MyException(String message, Throwable cause){
        super(message, cause);
    }

}
