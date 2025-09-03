package co.com.pragma.model.state;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class State {

    public Long id;
    public String name;
    public String description;

}
