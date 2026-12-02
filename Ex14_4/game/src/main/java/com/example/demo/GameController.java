package com.example.demo;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/game")
@CrossOrigin(origins = "*")        //안드로이드나 웹 클라이언트 접근 허용
public class GameController {
    private final GameService gameService;
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }
    //GET 요청으로 /game/guess?number=숫자 형태로 접근 시 호출
    @GetMapping("/start")
    public String startGame() {
        gameService.generateAnswer();
        return "게임이 시작되었습니다! \n 1~100 사이의 숫자를 맞혀보세요.";
    }
    //GET 요청으로 /game/guess?number=숫자 형태로 접근 시 호출
    @GetMapping("/guess")
    public GameResult guess(@RequestParam("number") int number) {
        return gameService.checkGuess(number);
    }
}
