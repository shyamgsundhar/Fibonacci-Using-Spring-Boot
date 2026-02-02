package org.example.fibonacciapi.controller;

import org.example.fibonacciapi.service.FibonacciService;
import org.example.fibonacciapi.model.FibonacciResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FibonacciController {

    @GetMapping("/fibonacci/{n}")
    public FibonacciResponse getFibonacci(@PathVariable int n) {
        int result = FibonacciService.fibonacci(n);
        return new FibonacciResponse(n, result);
    }
}
