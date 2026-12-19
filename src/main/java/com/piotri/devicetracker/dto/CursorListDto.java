package com.piotri.devicetracker.dto;

import java.util.List;

public record CursorListDto<T>(
    List<T> items,
    PageState page
) {
    public record PageState(
            int size,
            boolean hasNext,
            String nextCursor
    ) {}
}
