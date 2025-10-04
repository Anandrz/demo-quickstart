/*
 * Author      : Anand Kumar
 * Description : This Java project is developed solely for learning purposes.
 *               It is not intended for commercial use or distribution.
 *
 * © Anand Kumar. All rights reserved.
 */

package com.myGit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/myGitHub")
public class MyGitHubController {

    @GetMapping("/health")
    public String checkHealth(){
        return "MyGitHub service is up";
    }
}
