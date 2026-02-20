package br.dio.gof.strategy;

public class TestStrategy {

    public static void main(String[] args) {

        Behavior defensive = new DefensiveBehavior();
        Behavior normal = new NormalBehavior();
        Behavior agressive = new AgressiveBehavior();

        Robot robot = new Robot();
        robot.setBehavior(normal);
        robot.move();
        robot.move();

        robot.setBehavior(defensive);
        robot.move();

        robot.setBehavior(agressive);
        robot.move();
        robot.move();
        robot.move();
    }

}
