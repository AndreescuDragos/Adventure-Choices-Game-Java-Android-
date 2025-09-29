package com.example.jsadventure;

import android.view.View;

public class Story {
    GameScreen gs;
    String nextPosition1 , nextPosition2 , nextPosition3 , nextPosition4;
    boolean masterSword = false;
    boolean potion = false;
    boolean fightExperience = false;
    boolean crossbow = false;
    boolean skeletonkey = false;
    boolean keys = false;
    boolean monsterDied=false;
    boolean leftVisited=false;
    public Story(GameScreen gs){
        this.gs=gs;
    }

    public void selectPosition(String position){
        switch (position){
            case "startingPoint": startingPoint(); break;
            case "sign": sign(); break;
            case "dragon": dragon(); break;
            case "sword": sword(); break;
            case "pullTheSwordYes" :pullTheSwordYes(); break;
            case "drinkThePotion" : drinkThePotion(); break;
            case "pullTheSwordNo" : pullTheSwordNo(); break;
            case "caveman" : caveman(); break;
            case "goTitleScreen" : gs.goTitleScreen(); break;
            case "attackCaveman" : attackCaveman(); break;
            case "giveFood" : giveFood(); break;
            case "takepotion" : takePotion(); break;
            case "attackDragon" : attackDragon(); break;
            case "sneak" : sneak(); break;
            case "trap" : trap(); break;
            case "signs" : signs(); break;
            case "right" :right(); break;
            case "left" :left(); break;
            case "dead" :dead(); break;
            case "skeletonkey" :skeletonkey(); break;
            case "monster" :monster(); break;
            case "attackCreature" :attackCreature(); break;
            case "openChest" :openChest(); break;
            case "inChest1" : inChest1(); break;
            case "inChest2" : inChest2(); break;
            case "chests" :chests(); break;
            case "chest1" :chests1(); break;
            case "chest2" :chests2(); break;
            case "chest3" :chests3(); break;
            case "win" :win(); break;

        }
    }

    public void showAllButtons(){
        gs.button1.setVisibility(View.VISIBLE);
        gs.button2.setVisibility(View.VISIBLE);
        gs.button3.setVisibility(View.VISIBLE);
        gs.button4.setVisibility(View.VISIBLE);
    }
    public void startingPoint(){
        gs.image.setImageResource(R.drawable.trail);
        gs.text.setText("You are a treasure hunter and you have entered the most dangerous cave\n\nGood luck!");

        gs.button1.setText("Go north");
        gs.button2.setText("Go east");
        gs.button3.setText("Go west");
        gs.button4.setText("Read the sign");
        showAllButtons();

        nextPosition1="dragon";
        nextPosition2="caveman";
        nextPosition3="sword";
        nextPosition4="sign";
    }

    public void sign(){
        gs.image.setImageResource(R.drawable.sign);
        gs.text.setText("The sign says: \n\nThe great treasure is in the north");

        gs.button1.setText("Back");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="startingPoint";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void dragon(){
        gs.image.setImageResource(R.drawable.dragon);
        gs.text.setText("You saw a dragon protecting 3 chests \n\nWhat are you going to do? ");

        gs.button1.setText("Attack");
        gs.button2.setText("Sneak");
        gs.button3.setText("Run");
        gs.button4.setText("");
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="attackDragon";
        nextPosition2="sneak";
        nextPosition3="startingPoint";
        nextPosition4="";
    }

    public void attackDragon() {
        if (crossbow == true && fightExperience == true) {
            gs.image.setImageResource(R.drawable.dragonhead);
            gs.text.setText("Congratulations!\n\nWith your crossbow and the experience you gained in battles, " +
                    "You shot directly into the dragon's heart and the dragon fell to the ground");

            gs.button1.setText("Continue to the 3 chests");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "chests";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        } else if (crossbow == true && fightExperience == false) {
            gs.image.setImageResource(R.drawable.grave);
            gs.text.setText("You were killed by the dragon because you have no experience and it is difficult for you to shoot at the target with the crossbow\nYour adventure ends here.\n\nGAME OVER ");

            gs.button1.setText("Go to the game menu");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "goTitleScreen";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        } else if (masterSword == true && crossbow == false) {
            gs.image.setImageResource(R.drawable.grave);
            gs.text.setText("You were killed by the dragon because it is impossible to kill it with a sword . This dragon is very powerful\nYour adventure ends here.\n\nGAME OVER ");

            gs.button1.setText("Go to the game menu");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "goTitleScreen";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        } else if (masterSword == false) {
            gs.image.setImageResource(R.drawable.grave);
            gs.text.setText("You were killed by the dragon. Unfortunately, without a powerful weapon and no experience in combat, you cannot beat this dragon\nYour adventure ends here.\n\nGAME OVER ");

            gs.button1.setText("Go to the game menu");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "goTitleScreen";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        }
    }

        public void chests(){
            gs.image.setImageResource(R.drawable.think);
            gs.text.setText("Unfortunately, only one of the three chests contains treasure, the other two are traps.\n\nWhich one do you want to open?");

            gs.button1.setText("The chest on the left");
            gs.button2.setText("The chest in the middle");
            gs.button3.setText("The chest on the right");
            gs.button4.setText("");
            showAllButtons();
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1="chest1";
            nextPosition2="chest2";
            nextPosition3="chest3";
            nextPosition4="";
        }
    public void chests1(){
        gs.image.setImageResource(R.drawable.mimicchest);
        gs.text.setText("Unfortunately this chest was a trap chest that eliminated you");

        gs.button1.setText("Go to the game menu");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void chests2(){
        gs.image.setImageResource(R.drawable.opentreasurechest);
        gs.text.setText("CONGRATULATIONS! You opened the treasure chest, it's full of gold!");

        gs.button1.setText(">>>");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="win";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void win(){
        gs.image.setImageResource(R.drawable.opentreasurechest);
        gs.text.setText("You were a very brave and strong adventurer!\nYou eliminated all the monsters and went home with the treasure!");

        gs.button1.setText("The End");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void chests3(){
        gs.image.setImageResource(R.drawable.mimicchest);
        gs.text.setText("unfortunately this chest was a trap chest that eliminated you");

        gs.button1.setText("Go to the game menu");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void sneak(){
        gs.image.setImageResource(R.drawable.mantrap);
        gs.text.setText("Unfortunately, while you were sneaking, you stepped on a trap");

        gs.button1.setText(">>>");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="trap";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void trap(){
        gs.image.setImageResource(R.drawable.grave);
        gs.text.setText("The dragon heard you and eliminated you.\nYour adventure ends here.\n\nGAME OVER");

        gs.button1.setText("Go to the game menu");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void sword(){
        if (potion==false){
            gs.image.setImageResource(R.drawable.sword);
            gs.text.setText("Amazing! You find a Master Sword!\n\n If you have the necessary strength you can pull the sword out of the stone");

            gs.button1.setText("Pull the sword");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1="pullTheSwordNo";
            nextPosition2="";
            nextPosition3="";
            nextPosition4="";

        }if (potion==true){
            gs.image.setImageResource(R.drawable.sword);
            gs.text.setText("Amazing! You find a Master Sword!\n\n If you have the necessary strength you can pull the sword out of the stone");

            gs.button1.setText("Pull the sword");
            gs.button2.setText("Drink the potion and pull");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1="pullTheSwordNo";
            nextPosition2="drinkThePotion";
            nextPosition3="";
            nextPosition4="";
        }if (masterSword==true){
            signs();
        }

    }

    public void pullTheSwordNo(){
        gs.image.setImageResource(R.drawable.sword);
        gs.text.setText("Unfortunately you don't have the necessary strength to pull the sword out of the stone.\n\n" +
                " Come back later when you feel stronger");

        gs.button1.setText("Back");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="startingPoint";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void drinkThePotion(){
        gs.image.setImageResource(R.drawable.muscleup);
        gs.text.setText("You drank the potion and now you are stronger!");

        gs.button1.setText(">>>");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="pullTheSwordYes";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void pullTheSwordYes(){
        gs.image.setImageResource(R.drawable.sword1);
        gs.text.setText("Congratulations ! Now you have the Master Sword!\n\n The adventure is just beginning! Good Luck!");

        masterSword=true;

        gs.button1.setText("Keep going forward");
        gs.button2.setText("Back");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.VISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="signs";
        nextPosition2="startingPoint";
        nextPosition3="";
        nextPosition4="";
    }

    public void signs(){
        if (skeletonkey==false){
        gs.image.setImageResource(R.drawable.directionsigns);
        gs.text.setText("Now you have found a sign with directions to the left and right.\n\nIn which direction are you going?");

        gs.button1.setText("Go to the left side");
        gs.button2.setText("Go to the right side");
        gs.button3.setText("Go back");
        gs.button4.setText("");
        showAllButtons();
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="left";
        nextPosition2="right";
        nextPosition3="startingPoint";
        nextPosition4="";
        }if (skeletonkey==true){
            gs.image.setImageResource(R.drawable.directionsigns);
            gs.text.setText("You have already been to the left side, what do you want to do now?");

            gs.button1.setText("Go to the right side");
            gs.button2.setText("Go back");
            gs.button3.setText("");
            gs.button4.setText("");
            showAllButtons();
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1="right";
            nextPosition2="startingPoint";
            nextPosition3="";
            nextPosition4="";
        }
    }

    public void left(){
        gs.image.setImageResource(R.drawable.raiseskeleton);
        gs.text.setText("A skeleton with a key attached to its neck has come out of the ground and is attacking you.\n\nWhat will you do?");

        gs.button1.setText("Attack");
        gs.button2.setText("Go back");
        gs.button3.setText("");
        gs.button4.setText("");
        showAllButtons();
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="skeletonkey";
        nextPosition2="startingPoint";
        nextPosition3="";
        nextPosition4="";
    }

    public void skeletonkey(){
        gs.image.setImageResource(R.drawable.skeletonkey);
        gs.text.setText("Congratulations ! With the sword you have, you managed to cut this skeleton to pieces and took the skeleton key\n\n" +
                "Ahead this road is blocked, you have to go back");

        skeletonkey=true;

        gs.button1.setText("Go back");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="startingPoint";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }


    public void right(){
        gs.image.setImageResource(R.drawable.boulderdash);
        gs.text.setText("Unfortunately you stepped on a trap that triggered a huge boulder.");

        gs.button1.setText(">>>");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="dead";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void dead(){
        gs.image.setImageResource(R.drawable.knockout);
        gs.text.setText("Your adventure ends here.\n\nGAME OVER");

        gs.button1.setText("Go to the game menu");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }


    public void caveman(){
        if (potion==false){
        gs.image.setImageResource(R.drawable.caveman);
        gs.text.setText("A caveman is chasing you \n\n What will you do? ");

        gs.button1.setText("Fight");
        gs.button2.setText("Give him food");
        gs.button3.setText("Run");
        gs.button4.setText("");
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="attackCaveman";
        nextPosition2="giveFood";
        nextPosition3="startingPoint";
        nextPosition4="";
        }if (potion==true){
            monster();
        }
    }

    public void attackCaveman(){
        gs.image.setImageResource(R.drawable.grave);
        gs.text.setText("You were killed by the caveman because you have no weapon \nYour adventure ends here.\n\nGAME OVER");

        gs.button1.setText("Go to the game menu");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="goTitleScreen";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void giveFood(){
        gs.image.setImageResource(R.drawable.box);
        gs.text.setText("The caveman also gives you a box as a sign of thanks!\n\n" +
                "He said that there is something in the box that will make you stronger ");

        gs.button1.setText("Take the box and open it");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="takepotion";
        nextPosition2="";
        nextPosition3="";
        nextPosition4="";
    }

    public void takePotion(){
        gs.image.setImageResource(R.drawable.potion);
        gs.text.setText("Amazing! You received a potion");

        potion=true;

        gs.button1.setText("Keep going forward");
        gs.button2.setText("Go Back");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.VISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1="monster";
        nextPosition2="startingPoint";
        nextPosition3="";
        nextPosition4="";

    }

    public void monster() {

        if (monsterDied==false) {
            gs.image.setImageResource(R.drawable.troglodyte);
            gs.text.setText("A creature saw you! This creature guards a locked chest\n\nWhat will you do?");

            gs.button1.setText("Attack");
            gs.button2.setText("Go back");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.VISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "attackCreature";
            nextPosition2 = "startingPoint";
            nextPosition3 = "";
            nextPosition4 = "";
        }if (monsterDied==true){
            openChest();
        }
    }

    public void attackCreature() {

        if (masterSword==false) {
            gs.image.setImageResource(R.drawable.grave);
            gs.text.setText("Unfortunately without a weapon, you lost the fight and died.\nYour adventure ends here.\n\nGAME OVER");

            gs.button1.setText("Go to the game menu");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "goTitleScreen";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        }if (masterSword==true){
            gs.image.setImageResource(R.drawable.chest);
            gs.text.setText("Congratulations! With your master sword you managed to eliminate the creature .\n\nNow you can try to open the chest");

            fightExperience=true;
            monsterDied=true;

            gs.button1.setText("Open the chest");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "openChest";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        }
    }

    public void openChest() {

        if (skeletonkey==false&&keys==false) {
            gs.image.setImageResource(R.drawable.chest);
            gs.text.setText("You have no key to open this chest!\nCome back later when you have the key.");

            gs.button1.setText("Go back");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "startingPoint";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        } if (skeletonkey==true&&keys==false) {
            gs.image.setImageResource(R.drawable.openchest);
            gs.text.setText("Amazing! you opened this chest with skeleton key");


            gs.button1.setText("Look in the chest");
            gs.button2.setText("");
            gs.button3.setText("");
            gs.button4.setText("");
            gs.button2.setVisibility(View.INVISIBLE);
            gs.button3.setVisibility(View.INVISIBLE);
            gs.button4.setVisibility(View.INVISIBLE);

            nextPosition1 = "inChest1";
            nextPosition2 = "";
            nextPosition3 = "";
            nextPosition4 = "";
        }if (keys==true){
            startingPoint();
        }
    }
    public void inChest1() {

        gs.image.setImageResource(R.drawable.crossbow);
        gs.text.setText("You found a crossbow ");

        crossbow=true;

        gs.button1.setText(">>>");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1 = "inChest2";
        nextPosition2 = "";
        nextPosition3 = "";
        nextPosition4 = "";
    }

    public void inChest2() {

        gs.image.setImageResource(R.drawable.threekeys);
        gs.text.setText("You also found 3 keys and an old parchment on which it is written: \"Now you are ready to take the treasure, but be careful which chest you open...\" ");

        keys=true;

        gs.button1.setText("Go back");
        gs.button2.setText("");
        gs.button3.setText("");
        gs.button4.setText("");
        gs.button2.setVisibility(View.INVISIBLE);
        gs.button3.setVisibility(View.INVISIBLE);
        gs.button4.setVisibility(View.INVISIBLE);

        nextPosition1 = "startingPoint";
        nextPosition2 = "";
        nextPosition3 = "";
        nextPosition4 = "";
    }

}
