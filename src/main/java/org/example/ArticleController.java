package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/articles")
public class ArticleController {

    @Autowired
    private ArticleRepository articleRepository;

    // GET - Récupérer tous les articles
    @GetMapping
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    // GET - Récupérer un article par son ID
    @GetMapping("/{id}")
    public Optional<Article> getArticleById(@PathVariable Integer id) {
        return articleRepository.findById(id);
    }

    // POST - Créer un nouvel article
    @PostMapping
    public Article createArticle(@RequestBody Article article) {
        return articleRepository.save(article);
    }

    // PUT - Mettre à jour un article
    @PutMapping("/{id}")
    public Article updateArticle(@PathVariable Integer id, @RequestBody Article articleDetails) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article non trouvé avec l'id: " + id));

        article.setLibelle(articleDetails.getLibelle());
        article.setQuantity(articleDetails.getQuantity());
        article.setPrice(articleDetails.getPrice());

        return articleRepository.save(article);
    }

    // DELETE - Supprimer un article
    @DeleteMapping("/{id}")
    public String deleteArticle(@PathVariable Integer id) {
        articleRepository.deleteById(id);
        return "Article supprimé avec succès";
    }
}