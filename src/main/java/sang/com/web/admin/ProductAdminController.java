package sang.com.web.admin;

import sang.com.domain.Product;
import sang.com.repo.CategoryRepository;
import sang.com.repo.ProductRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/products")
@RequiredArgsConstructor
public class ProductAdminController {
    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("items", productRepo.findAll());
        return "admin/product/index";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new Product());
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/product/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("form") Product form, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("categories", categoryRepo.findAll());
            return "admin/product/form";
        }
        productRepo.save(form);
        return "redirect:/admin/products";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var p = productRepo.findById(id).orElseThrow();
        model.addAttribute("form", p);
        model.addAttribute("categories", categoryRepo.findAll());
        return "admin/product/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("form") Product form, BindingResult br, Model model) {
        if (br.hasErrors()) {
            model.addAttribute("categories", categoryRepo.findAll());
            return "admin/product/form";
        }
        form.setId(id);
        productRepo.save(form);
        return "redirect:/admin/products";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        productRepo.deleteById(id);
        return "redirect:/admin/products";
    }
}
