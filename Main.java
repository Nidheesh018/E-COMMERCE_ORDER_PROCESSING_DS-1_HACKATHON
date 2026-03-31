
import java.util.*;
public class Main {
    public static void main (String[]args){

        AddRecord x = new AddRecord();
        SearchRecord s = new SearchRecord();
        SortRecord sr = new SortRecord();
        QueueProcess q = new QueueProcess();
        PriorityHandler ph = new PriorityHandler();
        UndoOperation u = new UndoOperation();
        HashTable h = new HashTable();
        DisplayRecord d = new DisplayRecord();


        Scanner sc=new Scanner (System.in);
int ch=0;

System.out.println(" ██████                █████   ████   █    █  █    █  ██████  █████    █████  ██████           ████   █████   █████   ██████  █████           █████   █████    ████    █████  ██████   █████   █████  ██████  █    █   █████   ");
System.out.println(" █                    █       █    █  ██  ██  ██  ██  █       █    █  █       █               █    █  █    █  █    █  █       █    █          █    █  █    █  █    █  █       █       █       █         ██    ██   █  █        ");
System.out.println(" █████       █████    █       █    █  █ ██ █  █ ██ █  █████   █████   █       █████           █    █  █████   █    █  █████   █████           █████   █████   █    █  █       █████    ████    ████     ██    █ █  █  █  ███   ");
System.out.println(" █                    █       █    █  █    █  █    █  █       █   █   █       █               █    █  █   █   █    █  █       █   █           █       █   █   █    █  █       █            █       █    ██    █  █ █  █    █   ");
System.out.println(" ██████                █████   ████   █    █  █    █  ██████  █    █   █████  ██████           ████   █    █  █████   ██████  █    █          █       █    █   ████    █████  ██████  █████   █████   ██████  █   ██   ████    ");    



do{
System.out.println("ENTER +(1)+ FOR PERFORMING THIS OPERATION(.  REGISTER THE PRODUCT DESCRIPTION IN THE FILE   .)");

System.out.println("ENTER +(2)+ FOR PERFORMING THIS OPERATION(.  SEARCH OPERATION LINEAR SEARCH  .)");

System.out.println("ENTER +(3)+ FOR PERFORMING THIS OPERATION(.  SEARCH OPERATION BINARY SEARCH  .)");

System.out.println("ENTER +(4)+ FOR PERFORMING THIS OPERATION(.  SORTING USING BUBBLE SORT  .)");

System.out.println("ENTER +(5)+ FOR PERFORMING THIS OPERATION(.  QUEUE OPERATIONS (ENQUEUE & DEQUEUE)  .)");

System.out.println("ENTER +(6)+ FOR PERFORMING THIS OPERATION(.  PRIORITY QUEUE (HEAP INSERT & DELETE)  .)");

System.out.println("ENTER +(7)+ FOR PERFORMING THIS OPERATION(.  UNDO OPERATION USING STACK  .)");

System.out.println("ENTER +(8)+ FOR PERFORMING THIS OPERATION(.  HASH TABLE INSERT & DISPLAY  .)");

System.out.println("ENTER +(9)+ FOR PERFORMING THIS OPERATION(.  DISPLAY ALL RECORDS FROM FILE  .)");

System.out.println("ENTER +(10)+ FOR PERFORMING THIS OPERATION(.  DISPLAY RECORDS FROM LINKED LIST (MEMORY)  .)");

System.out.println("ENTER +(101)+ FOR PERFORMING THIS OPERATION(.  EXITING THIS OPERATION .)");


System.out.println("ENTER THE CHOICE YOU WANT TO PICK FROM THE OPTIONS ABOVE");
ch=sc.nextInt();

switch (ch) {
case 1:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{1}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
x.create();
break;


case 2:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{2}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
s.linearSearch();
break;


case 3:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{3}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
s.binarySearch();
break;


case 4:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{4}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
sr.bubble();
break;


case 5:
System.out.println("QUEUE OPERATIONS");
System.out.println("1.ENQUEUE  2.DEQUEUE");
int qch = sc.nextInt();

if (qch == 1) {
    System.out.println("ENTER DATA:");
    int y = sc.nextInt();
    q.enqueue(y);
} else if (qch == 2) {
    q.dequeue();
}
break;


case 6:
System.out.println("PRIORITY QUEUE");
System.out.println("1.INSERT  2.DELETE");
int pch = sc.nextInt();

if (pch == 1) {
    System.out.println("ENTER VALUE:");
    int y = sc.nextInt();
    ph.insert(y);   // FIXED (was ph.insert(5))
} else if (pch == 2) {
    ph.delete();
}
break;

case 7:
System.out.println("UNDO STACK");
System.out.println("1.PUSH  2.POP");
int uch = sc.nextInt();

if (uch == 1) {
    System.out.println("ENTER VALUE:");
    int y = sc.nextInt();
    u.push(y);
} else if (uch == 2) {
    u.pop();
}
break;

case 8:
System.out.println("HASH TABLE");
System.out.println("1.INSERT  2.DISPLAY");
int hch = sc.nextInt();

if (hch == 1) {
    System.out.println("ENTER KEY:");
    int y = sc.nextInt();
    h.insert(y);
} else if (hch == 2) {
    h.display();
}
break;

case 9:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{9}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
d.display();
break;


case 10:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{10}+");
System.out.println("YOU OPTION IS BEING PROCESSING PLEASE WAIT");
x.displayAll(); 
break;


case 101:
System.out.println("THANKS FOR CHOSSING THIS OPITION+{101}+");
System.out.println("YOU OPTION IS BEING PROCESED YOU ARE SUSESSFULL EXITED THE APLICATION ");
System.out.println("   ██████  █    █    ██    █    █  █   █           █    █   ████   █    █          ██████   ████   █████           █    █   █████  ██████  █    █   █████    ");
System.out.println("     ██    █    █   █  █   ██   █  █  █             █  █   █    █  █    █          █       █    █  █    █          █    █  █         ██    ██   █  █         ");
System.out.println("     ██    ██████  ██████  █ █  █  ███               ██    █    █  █    █          █████   █    █  █████           █    █   ████     ██    █ █  █  █  ███    ");
System.out.println("     ██    █    █  █    █  █  █ █  █  █              ██    █    █  █    █          █       █    █  █   █           █    █       █    ██    █  █ █  █    █    ");
System.out.println("     ██    █    █  █    █  █   ██  █   █             ██     ████    ████           █        ████   █    █           ████   █████   ██████  █   ██   ████     ");

    }
}while(ch!=101);


    }
}


