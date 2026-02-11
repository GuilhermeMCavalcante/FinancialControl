package com.financialcontrol.category;

import com.financialcontrol.common.ApiException;
import com.financialcontrol.security.AuthUtils;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    private final CategoryRepository repository;

    public CategoryController(CategoryRepository repository) { this.repository = repository; }

    public record CategoryRequest(@NotBlank String name, CategoryType type) {}

    @GetMapping
    public List<Category> list(@RequestParam(required = false) CategoryType type) {
        UUID userId = AuthUtils.userId();
        return type == null ? repository.findByUserId(userId) : repository.findByUserIdAndType(userId, type);
    }

    @PostMapping
    public Category create(@RequestBody @Valid CategoryRequest request) {
        Category c = new Category();
        c.setUserId(AuthUtils.userId());
        c.setName(request.name());
        c.setType(request.type());
        return repository.save(c);
    }

    @PutMapping("/{id}")
    public Category update(@PathVariable UUID id, @RequestBody @Valid CategoryRequest request) {
        Category c = repository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Categoria não encontrada"));
        c.setName(request.name());
        c.setType(request.type());
        return repository.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        Category c = repository.findByIdAndUserId(id, AuthUtils.userId()).orElseThrow(() -> new ApiException("Categoria não encontrada"));
        repository.delete(c);
    }
}
