package com.example.network_nodes_demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/nodes")
public class NodeController {

    private final NodeRepository repository = new NodeRepository();

    @GetMapping
    public List<Node> getAllNodes(){
        return repository.findAll();
    }

    // dodatno bi trebalo vratiti 404 Not Found ako čvor ne postoji
    @GetMapping("/{id}")
    public Node getNodeById(@PathVariable Long id){
        return repository.findByID(id);
    }

}
