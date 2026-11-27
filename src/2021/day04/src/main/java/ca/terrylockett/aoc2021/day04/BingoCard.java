package ca.terrylockett.aoc2021.day04;

import java.util.Objects;
import java.util.Optional;

public class BingoCard {

    final Integer[][] CARD;
    final boolean[][] MARKED;

    private BingoCard(Integer[][] card) {
        CARD =card;
        MARKED = new boolean[5][5];
    }

    public Optional<Integer> playNumber(Integer numberPlayed) {
        for (int row=0; row <5; row++) {
            for(int col=0; col <5; col++){
                if (Objects.equals(CARD[row][col], numberPlayed)) {
                    MARKED[row][col] = true;
                }
            }
        }

        if (isWinner(this)){
            return Optional.of(getScore(this, numberPlayed));
        }

        return Optional.empty();
    }


    private static Integer getScore(BingoCard card, int numberPlayed) {
        int sum = 0;
        for (int row=0; row <5; row++) {
            for(int col=0; col <5; col++) {
                if(!card.MARKED[row][col]) {
                    sum += card.CARD[row][col];
                }
            }
        }
        return sum * numberPlayed;
    }

    private static boolean isWinner(BingoCard card) {
        for (int i=0; i<5; i++) {
            if (card.MARKED[i][0] && card.MARKED[i][1] && card.MARKED[i][2] && card.MARKED[i][3] && card.MARKED[i][4]){
                return true;
            }
            if (card.MARKED[0][i] && card.MARKED[1][i] && card.MARKED[2][i] && card.MARKED[3][i] && card.MARKED[4][i]){
                return true;
            }
        }
        return false;
    }

    public static class BingoCardBuilder {

        Integer[][] card = new Integer[5][5];
        int index = 0;

        public void addRow(Integer[] row){
            card[index++] = row;
        }

        public BingoCard Build() {
            assert index==5;
            return new BingoCard(card);
        }
    }
}
