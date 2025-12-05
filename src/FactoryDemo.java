import java.util.Scanner;

class Robot {
    private String modelName;
    private int batteryLevel;
    private String status;

    public Robot(String modelName, int batteryLevel, String status) {
        this.modelName = modelName;
        this.batteryLevel = batteryLevel;
        this.status = status;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public String getModelName() {
        return modelName;
    }

    public String getStatus() {
        return status;
    }

    public void displayRobotInfo() {
        System.out.println(modelName + " " + batteryLevel + " " + status);
    }

    public boolean isBatteryEnough(int requiredAmount) {
        if (batteryLevel >= requiredAmount) return true;
        else return false;
    }

    public void consumeBattery(int amount) {
        if (batteryLevel - amount >= 0) {
            setBatteryLevel(batteryLevel - amount);
            displayRobotInfo();
        } else {
            setBatteryLevel(0);
            displayRobotInfo();
            System.out.println("Out of Charge");
        }
    }

    public void chargeBattery(int amount) {
        if (batteryLevel + amount < 100) {
            setStatus("CHARGİNG");
        } else if (batteryLevel + amount == 100) {
            setStatus("ACTİVE");
        }
    }
    public void performTask (Task t){
        System.out.println("Robot is attempting "+t.getTaskName());
        if(status.equals("Charging")){
            System.out.println("failure");
        }
        if (isBatteryEnough(t.getEnergyCost())==true){
            consumeBattery(t.getEnergyCost());
            System.out.println("Task done with success.");
        }else if(isBatteryEnough(t.getEnergyCost())==false){
            System.out.println("Failed to do the task");
        }
    }
    public void performTaskBatch(TaskBatch batch) {
        if (batch.getTaskCount() == 0) {
            System.out.println("Error: No tasks in batch.");
            return;
        }

        int totalCost = batch.getTotalEnergyCost();

        if (batteryLevel < totalCost) {
            System.out.println("Not enough charge for the batch.");
            return;
        }

        System.out.println("Processing the batch.");

        Task[] list = batch.getTasks();
        for (int i = 0; i < batch.getTaskCount(); i++) {
            performTask(list[i]);
        }

        displayRobotInfo();
    }

}

class Task {
    private String taskName;
    private int energyCost;
    public Task(String taskName,int energyCost){
        this.taskName=taskName;
        this.energyCost=energyCost;
    }

    public int getEnergyCost() {
        return energyCost;
    }

    public String getTaskName() {
        return taskName;
    }
    public void describeTask(){
        System.out.println(taskName+" cost "+energyCost+" energy.");
    }
}

class TaskBatch{
    private Task[] tasks;
    private int taskCount;
    public TaskBatch(){
        this.taskCount=0;
        this.tasks=new Task[5];
    }

    public void addTask(Task t){
        if(taskCount<5){
            tasks [taskCount]=t;
            taskCount++;
        }
        else System.out.println("Not enough space for this task");
    }

    public int getTaskCount() {
        return taskCount;
    }

    public int getTotalEnergyCost(){
        if(taskCount==0) {
            System.out.println("No task in a row.");
        }
        else {
            for (int a = 0; a < tasks.length; a++) {
                return tasks[a].getEnergyCost() + getTotalEnergyCost();
            }
        }
        return 0;
    }

    public Task[] getTasks() {
        if (taskCount==0){
            System.out.println("No tasks available.");
        }
        return tasks;
    }
    public void printBatchInfo(){
        if(taskCount>0) {
            for (int b = 0; b < taskCount; b++) {
                System.out.println(tasks[b]);
            }
        }else {
            System.out.println("No tasks available.");
        }
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        Robot robot1 = new Robot("SE115", 78, "ACTİVE");
        Robot robot2 = new Robot("SE116", 92, "ACTİVE");
        robot1.displayRobotInfo();
        robot2.displayRobotInfo();
        Scanner sc = new Scanner(System.in);
        System.out.print("Type the amount of battery to consume: ");
        int a = sc.nextInt();
        robot1.consumeBattery(a);
        robot2.consumeBattery(a);
        Task task=new Task("Cleaning",30);
        task.describeTask();
        robot1.displayRobotInfo();
        robot1.performTask(task);
        robot1.displayRobotInfo();
        Task task1=new Task("Cooking",40);
        Task task2=new Task("Air Cleaning",50);
        TaskBatch tasks = new TaskBatch();
        tasks.addTask(task1);
        tasks.addTask(task2);
        tasks.addTask(task);
        tasks.printBatchInfo();
        tasks.getTotalEnergyCost();


    }
}

