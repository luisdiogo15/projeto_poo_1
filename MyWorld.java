import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
{
    super(1200, 800, 1);
    
    GreenfootImage fundo = new GreenfootImage("fundo.png");
    fundo.scale(1200, 800);
    setBackground(fundo);

    ZIG zig = new ZIG();
    ZAG zag = new ZAG();

    addObject(zig, 250, 300);
    addObject(zag, 550, 300);
}
}
