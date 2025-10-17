package org.uasz;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "sa", produces = MediaType.APPLICATION_JSON_VALUE)
public class SaController {

    @GetMapping
    public List<Object> search(){

//        return List.of(new Sa(1,"Belle formation", 1));
        var greeting1 = List.of(new Sa(1,"Belle formation", 1));
        var greeting2 = List.of(new Sa(1,"mauvaise formation", 0));
        List<Object> list = new ArrayList<>();
        list.add(greeting1);
        list.add(greeting2);
        return list;
    }

    @GetMapping
    public String afficherMessage(){
        return "Analyse de sentiment permet de detecter les avis des utilisateurs";
    }
}
