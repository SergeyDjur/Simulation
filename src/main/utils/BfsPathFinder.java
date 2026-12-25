package main.utils;

import main.Coordinates;
import main.entity.Entity;
import main.gamemap.GameMap;

import java.util.*;

public class BfsPathFinder {
    private BfsPathFinder() {

    }

    public static List<Coordinates> find(GameMap gameMap, Coordinates currentPosition, Class<? extends Entity> targetEntity) {

        Queue<Coordinates> exploringCells = new ArrayDeque<>();
        Set<Coordinates> exploredCells = new HashSet<>();

        Map<Coordinates, Coordinates> parentKid = new HashMap<>();

        exploringCells.add(currentPosition);
        exploredCells.add(currentPosition);

        while (!exploringCells.isEmpty()) {
            Coordinates exploringCell = exploringCells.poll();


            if (gameMap.getEntity(exploringCell)
                    .filter(targetEntity::isInstance)
                    .isPresent()
            ) {
                return reversePath(parentKid, currentPosition, exploringCell);
            }

            List<Coordinates> neighbours = GameMapUtils.getNeighbours(gameMap, exploringCell);
            for (Coordinates neighbour : neighbours) {
                if (exploredCells.contains(neighbour)) {
                    continue;
                }

                if (!gameMap.getEntity(neighbour)
                        .map(targetEntity::isInstance)
                        .orElse(true)
                ) {
                    continue;
                }
                parentKid.put(neighbour, exploringCell);
                exploringCells.add(neighbour);
                exploredCells.add(neighbour);
            }

        }
        return List.of();

    }

    private static boolean isTarget(Entity exploringEntity, Class<? extends Entity> targetEntity) {
        return targetEntity.isInstance(exploringEntity);
    }

    private static List<Coordinates> reversePath(Map<Coordinates, Coordinates> parentKid, Coordinates start, Coordinates target) {
        List<Coordinates> path = new ArrayList<>();
        Coordinates current = target;
        while (current != null && !current.equals(start)) {
            path.add(current);
            current = parentKid.get(current);

        }
        Collections.reverse(path);
        return new ArrayList<>(path);

    }

}
