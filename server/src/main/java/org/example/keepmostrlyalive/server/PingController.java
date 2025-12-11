package org.example.keepmostrlyalive.server;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("ping")
public class PingController {
  @GetMapping
  public String pingGet() {
    return "pingGet";
  }

  @PostMapping
  public String pingPost() {
    return "pingPost";
  }

  @PutMapping
  public String pingPut() {
    return "pingPut";
  }
}
