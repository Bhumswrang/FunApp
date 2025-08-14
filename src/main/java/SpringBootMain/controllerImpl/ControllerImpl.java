package SpringBootMain.controllerImpl;
import SpringBootMain.api.ControllerApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerImpl implements ControllerApi {

    @Override
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("Welcome to the Home Page!");
    }

    @Override
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Hello, World!");
    }



}
