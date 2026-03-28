package br.com.fiap.produtosms.service;

import br.com.fiap.produtosms.entities.Usuario;
import br.com.fiap.produtosms.repositories.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final UsuarioRepository usuarioRepository;

    public CustomOAuth2UserService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = new DefaultOAuth2UserService().loadUser(userRequest);

        String login = oAuth2User.getAttribute("login");

        List<SimpleGrantedAuthority> authorities = this.usuarioRepository
                .findById(login)
                .map(Usuario::getRoles)
                .orElse(java.util.Set.of())
                .stream()
                .map(SimpleGrantedAuthority::new)
                .toList();

        return new DefaultOAuth2User(authorities, oAuth2User.getAttributes(), "login");
    }
}