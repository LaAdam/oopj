package UI;

public abstract class Command {
private String name;

public void execute(){}
public void undo(){
    System.out.println("Unimplmented");
}
public String getCommand(){return name;}
}
