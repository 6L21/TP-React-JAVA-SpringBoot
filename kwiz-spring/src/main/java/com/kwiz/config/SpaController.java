package com.kwiz.config;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Redirige les routes React Router vers index.html.
 * Seuls les chemins SANS extension (pas de ".") sont interceptés,
 * ce qui évite la boucle infinie sur "forward:/index.html".
 * Les routes /api/** et /h2-console/** sont exclues.
 */
@Controller
public class SpaController {

    // Chemins de 1 niveau : /questions, /results, etc.
    @GetMapping("/{path:^(?!api|h2-console|static)[^\\.]*}")
    public String forwardSingle() {
        return "forward:/index.html";
    }

    // Chemins imbriqués : /questions/1, /category/quiz/1, etc.
    @GetMapping("/{path:^(?!api|h2-console|static)[^\\.]*}/**")
    public String forwardDeep() {
        return "forward:/index.html";
    }
}
