package menu.message;

public enum InputMessage {
    INPUT_GUIDE_MESSAGE("원하시는 메뉴를 선택해주세요.\n1. 계산기\n2. 레이싱카\n3. 로또\n0. 종료");
    
    private final String message;

    InputMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
