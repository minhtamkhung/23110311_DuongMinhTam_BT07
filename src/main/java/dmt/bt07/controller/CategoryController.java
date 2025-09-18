package dmt.bt07.controller;

import dmt.bt07.entity.CategoryEntity;
import dmt.bt07.entity.ProductEntity;
import dmt.bt07.service.CategoryService;
import dmt.bt07.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@Autowired
	private ProductRepository productRepository;

	@GetMapping
	public String list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size,
			@RequestParam(required = false) String keyword, Model model) {
		Page<CategoryEntity> categoryPage = categoryService.getAll(PageRequest.of(page, size), keyword);

		model.addAttribute("categories", categoryPage.getContent());
		model.addAttribute("categoryPage", categoryPage);
		model.addAttribute("currentPage", page);
		model.addAttribute("totalPages", categoryPage.getTotalPages());
		model.addAttribute("keyword", keyword);
		model.addAttribute("size", size);

		return "admin/categories/list";
	}

	@GetMapping("/new")
	public String addForm(Model model) {
		model.addAttribute("category", new CategoryEntity());
		return "admin/categories/form";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute CategoryEntity category, @RequestParam("iconFile") MultipartFile iconFile) {
		try {
			if (!iconFile.isEmpty()) {
				String uploadDir = "D:\\uploads\\";
				File dir = new File(uploadDir);
				if (!dir.exists()) {
					dir.mkdirs();
				}

				String fileName = System.currentTimeMillis() + "_" + iconFile.getOriginalFilename();
				File dest = new File(uploadDir + fileName);
				iconFile.transferTo(dest);

				category.setIcon(fileName);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		categoryService.save(category);
		return "redirect:/admin/categories";
	}

	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		model.addAttribute("category", categoryService.getById(id));
		return "admin/categories/form";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		categoryService.delete(id);
		return "redirect:/admin/categories";
	}

	@GetMapping("/detail/{id}")
	public String detail(@PathVariable Long id, Model model) {
		CategoryEntity category = categoryService.getById(id);
		List<ProductEntity> products = productRepository.findByCategoryId(id);
		model.addAttribute("category", category);
		model.addAttribute("products", products);
		return "admin/categories/detail";
	}
}
