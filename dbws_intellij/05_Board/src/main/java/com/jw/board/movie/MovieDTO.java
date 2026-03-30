package com.jw.board.movie;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MovieDTO {
    //결과 뭐? or db tbl
    private int no;
    private String title;
    private String actor;
    private String img;
    private String story;
}
