package com.cn.controller.dice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
public class DiceController {

    private static final int MIN_COUNT = 1;
    private static final int MAX_COUNT = 20;
    private static final int MIN_SIDES = 2;
    private static final int MAX_SIDES = 100;
    private static final SecureRandom RANDOM = new SecureRandom();

    @GetMapping("/api/dice/roll")
    public DiceRollResponse roll(
            @RequestParam(defaultValue = "1") int count,
            @RequestParam(defaultValue = "6") int sides) {
        validate(count, sides);

        List<Integer> values = new ArrayList<Integer>();
        int total = 0;
        for (int i = 0; i < count; i++) {
            int value = RANDOM.nextInt(sides) + 1;
            values.add(value);
            total += value;
        }

        return new DiceRollResponse(count, sides, values, total, Instant.now().toString());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception.getMessage());
    }

    private void validate(int count, int sides) {
        if (count < MIN_COUNT || count > MAX_COUNT) {
            throw new IllegalArgumentException("骰子数量必须在 " + MIN_COUNT + " 到 " + MAX_COUNT + " 之间");
        }
        if (sides < MIN_SIDES || sides > MAX_SIDES) {
            throw new IllegalArgumentException("骰子面数必须在 " + MIN_SIDES + " 到 " + MAX_SIDES + " 之间");
        }
    }

    public static class DiceRollResponse {
        private final int count;
        private final int sides;
        private final List<Integer> rolls;
        private final int total;
        private final String rolledAt;

        public DiceRollResponse(int count, int sides, List<Integer> rolls, int total, String rolledAt) {
            this.count = count;
            this.sides = sides;
            this.rolls = Collections.unmodifiableList(new ArrayList<Integer>(rolls));
            this.total = total;
            this.rolledAt = rolledAt;
        }

        public int getCount() {
            return count;
        }

        public int getSides() {
            return sides;
        }

        public List<Integer> getRolls() {
            return rolls;
        }

        public int getTotal() {
            return total;
        }

        public String getRolledAt() {
            return rolledAt;
        }
    }
}
