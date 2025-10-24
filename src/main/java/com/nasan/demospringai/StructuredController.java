package com.nasan.demospringai;

import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.converter.BeanOutputConverter;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class  StructuredController {

    private final OllamaChatModel chatModel;
    public StructuredController(OllamaChatModel chatModel) {
        this.chatModel = chatModel;
    }

    //and film date as date and director of film as director
    @GetMapping("/by-author")
    public Author hello(@RequestParam(defaultValue = "Robert C. Martin") String author){
        String template = """
               Generate  a list of books written by {author}.  and  personal link  .
                   {format}
                """;

        BeanOutputConverter<Author> beanOutputConverter =  new BeanOutputConverter<>(Author.class);
        String format = beanOutputConverter.getFormat();
        PromptTemplate promptTemplate =  new PromptTemplate(template, Map.of("author", author, "format", format));
        Generation generation = chatModel.call(promptTemplate.create()).getResult();
        return beanOutputConverter.convert(generation.getOutput().getText());
    }

    //       String template = """
    //                Generate  a list of books written by {author}.  and  personal link and his age  .
    //                   {format}
    //                """;

    @GetMapping("/actor")
    public ActorFilms actorFilm(){
        String template = """
                Generate the filmography of 5 movies for Angelina Jolie . 
                {format}
                """;

        BeanOutputConverter<ActorFilms> beanOutputConverter =  new BeanOutputConverter<>(new ParameterizedTypeReference<ActorFilms>() { });
        String format = beanOutputConverter.getFormat();
        PromptTemplate promptTemplate =  new PromptTemplate(template, Map.of( "format", format));
        Generation generation = chatModel.call(promptTemplate.create()).getResult();
        return beanOutputConverter.convert(generation.getOutput().getText());

    }

    @GetMapping("/actorList")
    public List<ActorFilms> actorsFilms(){
        String template = """
                Generate the filmography of 5 movies for Angelina Jolie and Emma watson. 
                   {format}
                """;
        BeanOutputConverter<List<ActorFilms>> beanOutputConverter = new BeanOutputConverter<>(new ParameterizedTypeReference<List<ActorFilms>>() { });
        String format = beanOutputConverter.getFormat();
        PromptTemplate promptTemplate =  new PromptTemplate(template, Map.of( "format", format));
        Generation generation = chatModel.call(promptTemplate.create()).getResult();
        return beanOutputConverter.convert(generation.getOutput().getText());


    }
}
