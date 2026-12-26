package roomescape.exception;

public class TimeInUseException extends RuntimeException {
    public TimeInUseException() {
        super("예약이 있는 시간은 삭제할 수 없습니다.");
    }
}
