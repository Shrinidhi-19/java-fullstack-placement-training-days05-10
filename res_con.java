package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class res_con {
    @GetMapping("/reshtml")
    public String resc(){
        return "<h1>Lorem Pararaph</h1>" +
                "<p style = \"color:'maroon'; font-family:'Algerian';\" >Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since 1966, when designers at Letraset and James Mosley, the librarian at St Bride Printing Library, took a 1914 Cicero translation and scrambled it to make dummy text for Letraset's Body Type sheets. It has survived not only many decades, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised thanks to these sheets and more recently with desktop publishing software including versions of Lorem Ipsum.</p>" +
                "<center><img src = \'https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTitnQZ08JK2CSKuoZkK8x4st_-nAK-dUTr6Q&s'></img> <img style = \"width: 200px;\" src = \'lorem_image.png'></img></center>" +
                "<center><button onclick=\"cl_alt()\">Click Me</button></center><br>" +
                "<script> function cl_alt(){ alert('This is Lorem page'); } </script>";
    }
}
