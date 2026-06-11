package com.kwiz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * TODO 6.3 / 6.4 — Configuration Spring Security.
 *
 * Concepts clés :
 * - @Configuration + @EnableWebSecurity : active Spring Security
 * - SecurityFilterChain : chaîne de filtres HTTP (remplace l'ancienne
 * WebSecurityConfigurerAdapter)
 * - csrf().disable() : désactivé car l'API REST est stateless (pas de session
 * côté serveur)
 * - cors(Customizer.withDefaults()) : délègue à CorsConfig
 * - SessionCreationPolicy.STATELESS : aucun cookie de session — chaque requête
 * porte ses credentials
 * - permitAll() : accès public, sans authentification
 * - hasRole("ADMIN") : nécessite le rôle ADMIN (Spring préfixe automatiquement
 * "ROLE_")
 * - httpBasic() : auth via en-tête HTTP "Authorization: Basic <base64>"
 * - BCryptPasswordEncoder : hachage irréversible (jamais stocker un mot de
 * passe en clair)
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

   /**
   * TODO 6.3 — Définir les règles d'accès aux endpoints.
   *
   * Règles à implémenter (dans l'ordre — la première correspondance l'emporte) :
   * 1. Tous les GET /api/** → public (lecture des questions, validation)
   * 2. POST /api/questions → réservé au rôle ADMIN
   * 3. Assets statiques (SPA React) → public
   * 4. Tout le reste → public (routes React SPA)
   *
   * Étapes :
   * 1. Désactiver CSRF : .csrf(csrf -> csrf.disable())
   * 2. Activer CORS : .cors(Customizer.withDefaults())
   * 3. Session stateless : .sessionManagement(sess ->
   * sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   * 4. Règles :
   * .authorizeHttpRequests(auth -> auth
   * .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
   * .requestMatchers(HttpMethod.POST, "/api/questions").hasRole("ADMIN")
   * .requestMatchers("/", "/index.html", "/static/**", "/*.js", "/*.css",
   * "/manifest.json", "/robots.txt", "/error").permitAll()
   * .anyRequest().permitAll()
   * )
   * 5. Auth Basic : .httpBasic(Customizer.withDefaults())
   */
  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        .cors(Customizer.withDefaults())
        .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .authorizeHttpRequests(auth -> auth
            .requestMatchers("/", "/index.html").permitAll()
            .requestMatchers(HttpMethod.GET, "/api/questions/**").permitAll()
            .requestMatchers(HttpMethod.POST, "/api/questions/**").hasRole("ADMIN")
            .anyRequest().authenticated())
        .httpBasic(Customizer.withDefaults());

    return http.build();
  }

  /**
   * TODO 6.4 — Créer un utilisateur admin en mémoire pour la démonstration.
   *
   * En production, on utilise un UserDetailsService basé sur la BDD.
   *
   * Étapes :
   * 1.
   * User.builder().username("admin").password(passwordEncoder().encode("admin123")).roles("ADMIN").build()
   * 2. Retourner new InMemoryUserDetailsManager(admin)
   *
   * Test : curl -u admin:admin123 -X POST http://localhost:8080/api/questions -H "Content-Type: application/json" -d '{...}'
   */
  @Bean
  public UserDetailsService userDetailsService() {
    // TODO 6.4 — Créer l'utilisateur admin (voir Étapes ci-dessus)
    UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("admin123"))
            .roles("ADMIN")
            .build();
    return new InMemoryUserDetailsManager(admin);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
