package ra.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ra.demo.Category.Category;
import ra.demo.Repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    @Transactional
    public boolean save(Category category) {
        return categoryRepository.save(category);
    }

    @Transactional(readOnly = true)
    public Category findById(long id) {
        return categoryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(long id) {
        return categoryRepository.delete(id);
    }

    @Transactional
    public boolean existsByCateName(String cateName) {
        return categoryRepository.existByCateName(cateName);
    }
}
