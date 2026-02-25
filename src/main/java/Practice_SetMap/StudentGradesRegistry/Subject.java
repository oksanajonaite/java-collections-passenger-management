package Practice_SetMap.StudentGradesRegistry;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Subject {

    private List<Integer> grades;
    private String name;


}
