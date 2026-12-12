import processing.core.PImage;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Demon extends Movable{
        public static final String DEMON_KEY = "demon";
        public static final int DEMON_ANIMATION_PERIOD = 0;
        public static final int DEMON_ACTION_PERIOD = 1;
        public static final int DEMON_NUM_PROPERTIES = 2;

        public Demon(String id, Point position, List<PImage> images, double actionPeriod, double animationPeriod) {
            super(id, position, images, actionPeriod, animationPeriod);
        }

        @Override
        public void executeActivity(WorldModel world, ImageStore imageStore, EventScheduler scheduler) {
            Optional<Entity> demonTarget = world.findNearest(this.getPosition(), new ArrayList<>(List.of(Dude.class)));

            if (demonTarget.isPresent()) {
                Point tgtPos = demonTarget.get().getPosition();

                if (this.moveTo(world, demonTarget.get(), scheduler)) {

                    //Sapling sapling = new Sapling(Sapling.SAPLING_KEY + "_" + fairyTarget.get().getId(), tgtPos,
                            //imageStore.getImageList(Sapling.SAPLING_KEY), Sapling.SAPLING_ACTION_ANIMATION_PERIOD,
                            //Sapling.SAPLING_ACTION_ANIMATION_PERIOD, 0, Sapling.SAPLING_HEALTH_LIMIT);

                    world.removeEntityAt(tgtPos);
                    //sapling.scheduleActions(scheduler, world, imageStore);
                }
            }

            scheduler.scheduleEvent(this, new Activity(this, world, imageStore), this.getActionPeriod());
        }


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
