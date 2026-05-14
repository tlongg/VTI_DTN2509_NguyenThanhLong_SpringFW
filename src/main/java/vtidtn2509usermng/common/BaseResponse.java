package vtidtn2509usermng.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BaseResponse<T> {
    private Integer code;
    private T data;
    private String message;
    private Metadata metadata;

    public BaseResponse(Integer code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public static <T> BaseResponse<List<T>> toPage(Integer code, String message, Page page) {
        BaseResponse<List<T>> response = new BaseResponse<List<T>>();
        response.setCode(code);
        response.setMessage(message);
        response.setData(page.getContent());
        Metadata metadata = new Metadata(page.getNumber(),page.getSize(),page.getTotalPages());
        response.setMetadata(metadata);
        return response;

    }
}
