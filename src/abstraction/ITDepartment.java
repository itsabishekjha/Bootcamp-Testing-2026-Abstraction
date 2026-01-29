package abstraction;

public abstract class ITDepartment implements Employee {

	public abstract void dept();
	public abstract void salary();
	
	@Override
	public void SetUp() {
		System.out.println("SetUp: Dell Desktop setup");
	}
	@Override
	public void support() {
		System.out.println("Support: IT Service Desk");
	}
	
}
