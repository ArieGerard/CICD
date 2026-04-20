package com.example.comments;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Controller
public class CommentController {

    private final List<Comment> comments = new ArrayList<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    public CommentController() {
        comments.add(new Comment(idSeq.getAndIncrement(), "Ada Lovelace",
                "Automating the build means the deploy can't forget a step.",
                LocalDateTime.now().minusHours(3)));
        comments.add(new Comment(idSeq.getAndIncrement(), "Grace Hopper",
                "Containers ship the same bits from laptop to production.",
                LocalDateTime.now().minusHours(2)));
        comments.add(new Comment(idSeq.getAndIncrement(), "Linus Torvalds",
                "Talk is cheap. Show me the pipeline.",
                LocalDateTime.now().minusMinutes(40)));
    }

    @GetMapping("/")
    public String index(@RequestParam(value = "q", required = false) String q, Model model) {
        List<Comment> visible = new ArrayList<>();
        String query = q == null ? "" : q.trim().toLowerCase();
        for (Comment c : comments) {
            if (query.isEmpty()
                    || c.getAuthor().toLowerCase().contains(query)
                    || c.getText().toLowerCase().contains(query)) {
                visible.add(c);
            }
        }
        model.addAttribute("comments", visible);
        model.addAttribute("q", q == null ? "" : q);
        return "index";
    }

    @PostMapping("/comments")
    public String add(@RequestParam String author, @RequestParam String text) {
        String a = author == null || author.isBlank() ? "Anonymous" : author.trim();
        String t = text == null ? "" : text.trim();
        if (!t.isEmpty()) {
            comments.add(new Comment(idSeq.getAndIncrement(), a, t, LocalDateTime.now()));
        }
        return "redirect:/";
    }
}
