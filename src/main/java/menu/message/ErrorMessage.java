package menu.message;

public enum ErrorMessage {
    NUMBER_FORMAT_ERROR_MESSAGE("해당하는 숫자를 올바르게 입력 후 엔터 키를 눌러주세요."),
    NUMBER_INVALID_ERROR_MESSAGE("해당하는 숫자를 올바르게 입력 후 엔터 키를 눌러주세요.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getMessage(String input) {
        return message + input;
    }
}
