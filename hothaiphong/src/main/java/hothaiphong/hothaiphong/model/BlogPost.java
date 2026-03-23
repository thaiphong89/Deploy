package hothaiphong.hothaiphong.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlogPost {
    private int id;
    private String title;
    private String summary;
    private String category;
    private String date;
    private String url;
    private String readTime;
}
