package com.example.app.mapper;

import com.example.app.entity.DemoNote;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface DemoNoteMapper {
    List<DemoNote> findRecent(@Param("limit") int limit);

    int insert(DemoNote note);
}
