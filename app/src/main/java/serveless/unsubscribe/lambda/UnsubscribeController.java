package serveless.unsubscribe.lambda;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.Status;

@Controller("/unsubscribe/{id}")
public class UnsubscribeController {

    @Delete
    @Status(HttpStatus.NO_CONTENT)
    public void unsubscribe(String id) {
    }

}
