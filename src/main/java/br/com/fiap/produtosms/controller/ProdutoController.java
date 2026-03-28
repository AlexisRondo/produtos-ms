package br.com.fiap.produtosms.controller;

import br.com.fiap.produtosms.dto.ProdutoDto;
import br.com.fiap.produtosms.entities.Produto;
import br.com.fiap.produtosms.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Controller
@RequestMapping("/produtos")
public class ProdutoController extends CommonController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public String index(Model model) {
        List<ProdutoDto> produtos = ProdutoDto.from(this.produtoService.findAll());
        model.addAttribute("produtos", produtos);
        return "produtos";
    }

    @GetMapping("/detalhe/{id}")
    public String detalhe(@PathVariable("id") UUID id, Model model) {
        ProdutoDto produtoDto;
        try {
            var produto = this.produtoService.findById(id);
            produtoDto = ProdutoDto.from(produto);
        } catch (NoSuchElementException e) {
            produtoDto = ProdutoDto.empty(id);
        }
        model.addAttribute("produto", produtoDto);
        return "detalhe-produto";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("produto", ProdutoDto.empty(UUID.randomUUID()));
        return "detalhe-produto";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute ProdutoDto produto) {
        Produto entidade = produto.toEntity();
        if (!this.produtoService.existsById(entidade.getId())) {
            entidade.setId(null);
        }
        this.produtoService.saveOrUpdate(entidade);
        return "redirect:/produtos";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") UUID id) {
        this.produtoService.deleteById(id);
        return "redirect:/produtos";
    }
}