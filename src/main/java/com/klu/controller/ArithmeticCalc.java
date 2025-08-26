package com.klu.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@CrossOrigin("*")
public class ArithmeticCalc {
 @GetMapping("add/{A}/{B}")
 public String add(@PathVariable("A") int a,@PathVariable("B") int b) {
  return "Addition ="+(a+b);
 }
 @GetMapping("subtract/{A}/{B}")
 public String subtract(@PathVariable("A") int a,@PathVariable("B") int b) {
  return "Subtraction ="+(a-b);
 }
 @GetMapping("multiply/{A}/{B}")
 public String multiply(@PathVariable("A") int a,@PathVariable("B") int b) {
  return "Multiplication ="+(a*b);
 }
 @GetMapping("divide/{A}/{B}")
 public String divide(@PathVariable("A") int a,@PathVariable("B") int b) {
  return "Division ="+(a/b);
 }
}