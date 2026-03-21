package com.example.memo.controller;

import com.example.memo.common.Result;
import com.example.memo.entity.Memo;
import com.example.memo.service.MemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/memo")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MemoController {

    private final MemoService memoService;

    @PostMapping("/add")
    public Result<Memo> addMemo(@RequestBody Map<String, String> params) {
        try {
            String title = params.get("title");
            String content = params.get("content");
            Memo memo = memoService.addMemo(title, content);
            return Result.success("添加成功", memo);
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("添加失败：" + e.getMessage());
        }
    }

    @GetMapping("/list")
    public Result<List<Memo>> getAllMemos() {
        try {
            List<Memo> memos = memoService.getAllMemos();
            return Result.success("查询成功", memos);
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> deleteMemo(@PathVariable Long id) {
        try {
            boolean deleted = memoService.deleteMemo(id);
            if (deleted) {
                return Result.success("删除成功", null);
            } else {
                return Result.error("备忘录不存在");
            }
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("删除失败：" + e.getMessage());
        }
    }

    @GetMapping("/get/{id}")
    public Result<Memo> getMemoById(@PathVariable Long id) {
        try {
            Memo memo = memoService.getMemoById(id);
            if (memo != null) {
                return Result.success("查询成功", memo);
            } else {
                return Result.error("备忘录不存在");
            }
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("查询失败：" + e.getMessage());
        }
    }

    @PutMapping("/update/{id}")
    public Result<Memo> updateMemo(@PathVariable Long id, @RequestBody Map<String, String> params) {
        try {
            String title = params.get("title");
            String content = params.get("content");
            Memo memo = memoService.updateMemo(id, title, content);
            if (memo != null) {
                return Result.success("更新成功", memo);
            } else {
                return Result.error("备忘录不存在");
            }
        } catch (IllegalArgumentException e) {
            return Result.error(e.getMessage());
        } catch (Exception e) {
            return Result.error("更新失败：" + e.getMessage());
        }
    }
}
