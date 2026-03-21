package com.example.memo.service;

import com.example.memo.entity.Memo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MemoService {

    private final Map<Long, Memo> memoStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Memo addMemo(String title, String content) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("内容不能为空");
        }

        Memo memo = Memo.builder()
                .id(idGenerator.getAndIncrement())
                .title(title.trim())
                .content(content.trim())
                .createTime(LocalDateTime.now())
                .updateTime(LocalDateTime.now())
                .build();

        memoStore.put(memo.getId(), memo);
        return memo;
    }

    public List<Memo> getAllMemos() {
        return new ArrayList<>(memoStore.values()).stream()
                .sorted((a, b) -> b.getCreateTime().compareTo(a.getCreateTime()))
                .toList();
    }

    public Memo getMemoById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID 必须为正整数");
        }
        return memoStore.get(id);
    }

    public boolean deleteMemo(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID 必须为正整数");
        }
        Memo memo = memoStore.get(id);
        if (memo == null) {
            return false;
        }
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return memoStore.remove(id) != null;
    }

    public Memo updateMemo(Long id, String title, String content) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID 必须为正整数");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("内容不能为空");
        }

        Memo memo = memoStore.get(id);
        if (memo == null) {
            return null;
        }

        memo.setTitle(title.trim());
        memo.setContent(content.trim());
        memo.setUpdateTime(LocalDateTime.now());

        return memo;
    }
}
