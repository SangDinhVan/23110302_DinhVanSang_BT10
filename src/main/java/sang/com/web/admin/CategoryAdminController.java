package sang.com.web.admin;

import sang.com.domain.Category;
import sang.com.repo.CategoryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class CategoryAdminController {
    private final CategoryRepository categoryRepo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", categoryRepo.findAll());
        return "admin/category/index";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new Category());
        return "admin/category/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("form") Category form, BindingResult br) {
        if (br.hasErrors()) return "admin/category/form";
        categoryRepo.save(form);
        return "redirect:/admin/categories";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var cat = categoryRepo.findById(id).orElseThrow();
        model.addAttribute("form", cat);
        return "admin/category/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("form") Category form, BindingResult br) {
        if (br.hasErrors()) return "admin/category/form";
        form.setId(id);
        categoryRepo.save(form);
        return "redirect:/admin/categories";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        categoryRepo.deleteById(id);
        return "redirect:/admin/categories";
    }
}
