package main.utils;

import main.Coordinates;
import main.entity.Entity;
import main.gameMap.GameMap;

import java.util.*;

public class BFSPathFinder {
    private BFSPathFinder() {

    }


    public static List<Coordinates> findPath(GameMap gameMap, Coordinates currentPosition, Class<? extends Entity> targetEntity) {

        Queue<Coordinates> exploringCells = new ArrayDeque<>();
        Set<Coordinates> exploredCells = new HashSet<>();

        Map<Coordinates, Coordinates> parentKid = new HashMap<>();

        exploringCells.add(currentPosition);
        exploredCells.add(currentPosition);

        while (!exploringCells.isEmpty()) {
            Coordinates exploringCell = exploringCells.poll();
            Entity exploringEntity = gameMap.getEntityAtCoordinate(exploringCell);

            if (isTarget(exploringEntity, targetEntity)) {
                return reversePath(parentKid, currentPosition, exploringCell);
            }

            List<Coordinates> neighbours = getNeighbours(gameMap, exploringCell);
            for (Coordinates neighbour : neighbours) {
                if (exploredCells.contains(neighbour)) {
                    continue;
                }
                Entity neighbourEntity = gameMap.getEntityAtCoordinate(neighbour);
                if (neighbourEntity != null && !targetEntity.isInstance(neighbourEntity)) {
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


    private static final List<Coordinates> COORDINATES_SHIFT =
            List.of(new Coordinates(0, +1),

                    new Coordinates(0, -1),

                    new Coordinates(+1, 0),

                    new Coordinates(-1, 0),

                    new Coordinates(+1, +1),

                    new Coordinates(+1, -1),

                    new Coordinates(-1, +1),

                    new Coordinates(-1, -1));


    private static List<Coordinates> getNeighbours(GameMap gameMap, Coordinates exploringCell) {
        List<Coordinates> neighbours = new ArrayList<>();
        for (Coordinates shift : COORDINATES_SHIFT) {
            Coordinates neighbour = new Coordinates(exploringCell.row() + shift.row(), exploringCell.column() + shift.column());
            if (GameMapUtils.isInsideMap(gameMap, neighbour)) {
                neighbours.add(neighbour);
            }

        }
        return neighbours;
    }

    private static List<Coordinates> reversePath(Map<Coordinates, Coordinates> kidParent, Coordinates start, Coordinates target) {
        List<Coordinates> path = new ArrayList<>();
        Coordinates current = target;
        while (current != null && !current.equals(start)) {
            path.add(current);
            current = kidParent.get(current);

        }
        Collections.reverse(path);
        return new ArrayList<>(path);


    }


}
