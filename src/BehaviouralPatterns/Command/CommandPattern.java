package BehaviouralPatterns.Command;

import java.util.Stack;

class Light{
    public void on(){
        System.out.println("Light turned ON");
    }
    public void off(){
        System.out.println("Light turned OFF");
    }
}

class AC{
    public void on(){
        System.out.println("AC turned ON");
    }
    public void off(){
        System.out.println("AC turned OFF");
    }
}

interface Command{
    void execute() ;
    void undo() ;
}

class LightOnCommand implements Command{
    private Light light ;
    public LightOnCommand(Light light){
        this.light = light ;
    }
    public void execute(){
        light.on();
    }
    public void undo(){
        light.off() ;
    }
}

class LightOffCommand implements Command{
    private Light light ;
    public LightOffCommand(Light light){
        this.light = light ;
    }
    public void execute(){
        light.off();
    }
    public void undo(){
        light.on() ;
    }
}

class ACOnCommand implements Command{
    private AC ac ;
    public ACOnCommand(AC ac){
        this.ac = ac ;
    }
    public void execute(){
        ac.on() ;
    }
    public void undo(){
        ac.off() ;
    }
}

class ACOffCommand implements Command{
    private AC ac ;
    public  ACOffCommand(AC ac){
        this.ac = ac ;
    }
    public void execute(){
        ac.off() ;
    }
    public void undo(){
        ac.on() ;
    }
}

class RemoteControl{
    private Command[] buttons = new Command[4] ;
    private Stack<Command> commandHistory = new Stack<>() ;
    public void setCommand(int slot , Command command){
        buttons[slot] = command ;
    }
    public void pressButton(int slot){
        if(buttons[slot] != null){
            buttons[slot].execute();
            commandHistory.push(buttons[slot]) ;
        }else{
            System.out.println("No command assigned to slot: " + slot);
        }
    }
    public void pressUndo(){
        if(! commandHistory.isEmpty()){
            commandHistory.pop().undo() ;
        }
        else{
            System.out.println("No commands to undo. ");
        }
    }

}

public class CommandPattern {

}
