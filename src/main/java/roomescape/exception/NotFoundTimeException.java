package roomescape.exception;

public class NotFoundTimeException extends RuntimeException {
    public NotFoundTimeException(Long id) {
        super(id + "번 시간을 찾을 수 없습니다.");
    }
}
