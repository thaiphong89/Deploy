package hothaiphong.hothaiphong.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Certification {
    private int id;
    private String name;
    private String description;
    private String verifyUrl;
    private String icon;
}
