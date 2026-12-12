import processing.core.PImage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Demon extends Movable{
        public static final String DEMON_KEY = "demon";
        public static final int DEMON_ANIMATION_PERIOD = 1;
        public static final int DEMON_ACTION_PERIOD = 1;

        public Demon(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod) {
            super(id, position, images, actionPeriod, animationPeriod);
        }

        //modeled after fairy function, just moves. in the move to, the remove is convered.
        @Override
        public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
            Optional<Entity> demonTarget = world.findNearest(this.getPosition(), new ArrayList<>(List.of(DudeFull.class)));

            if (demonTarget.isPresent()) {
                this.moveTo(world, demonTarget.get(), scheduler);
            }

            scheduler.scheduleEvent(this, new Activity(this, world, imageStore), this.getActionPeriod());
        }

        //allows the demon to remove dudes
    @Override
    public boolean isInvalidMove(WorldModel world, Point destination) {
        return world.isOccupied(destination) &&
                world.getOccupancyCell(destination).getClass() != DudeFull.class;
    }

    //move to removes the entity, so can keep this function the same as the one in the fairy class
        public boolean moveTo(WorldModel world, Entity target, EventScheduler scheduler) {
            if (this.getPosition().adjacent(target.getPosition())) {
                world.removeEntity(scheduler, target);
                return true;
            } else {
                Point nextPos = this.nextPosition(world, target.getPosition());

                if (!this.getPosition().equals(nextPos)) {
                    world.moveEntity(scheduler, this, nextPos);
                }
                return false;
            }
        }







}
