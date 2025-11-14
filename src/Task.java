
public class Task {

	private String title;
	private String deadline;
	private int priority; // 1=低, 2=中, 3=⾼ 
	
	void showTask() {
		System.out.println("【タスク】"+title+"/　締め切り："+ deadline+"/　優先度："+priority+"");

	}
	{
		this.title = "未設定";
		this.deadline = "未定";
		this.priority =-1;

	}
	
	Task(String title, String deadline, int priority){
		this.title = title;
		this.deadline = deadline;
		this.priority =priority;
	}
	public Task(){
		System.out.println("※未設定のタスクを作成しました");;
		
	}
	public Task(String title){
		this.title = title;
		
		
	}
	public Task(int priority){
		this.priority =priority;
		
	}
	public  Task(String title, int priority){
		this.title = title;
		this.priority =priority;
		
	}
	public Task(String title, String deadline){
		this.title = title;
		this.deadline = deadline;
		
	}
	
	public void setTitle(String title) {  
        this.title = title; 
} 



public void setDeadline(String deadline) {  
        this.deadline = deadline; 
} 



public void setPriority(int priority) {  
        this.priority = priority; 
} 


}

	class chii{
		
	}



