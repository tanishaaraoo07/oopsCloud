// 1. ENCAPSULATION - Private fields with controlled access
class CloudResource {
    private String resourceId;
    private String name;
    private String region;
    private double costPerHour;
    private boolean isRunning;
    
    public CloudResource(String resourceId, String name, String region, double costPerHour) {
        this.resourceId = resourceId;
        this.name = name;
        this.region = region;
        this.costPerHour = costPerHour;
        this.isRunning = false; // Default stopped
    }
    
    // Getters and Setters (Encapsulation)
    public String getResourceId() { return resourceId; }
    public String getName() { return name; }
    public String getRegion() { return region; }
    public double getCostPerHour() { return costPerHour; }
    public boolean isRunning() { return isRunning; }
    
    public void setName(String name) { this.name = name; }
    public void setRegion(String region) { this.region = region; }
    public void setCostPerHour(double costPerHour) { this.costPerHour = costPerHour; }
    
    // Methods for resource management
    public void start() { this.isRunning = true; }
    public void stop() { this.isRunning = false; }
    
    // Method to be overridden (Polymorphism)
    public String getResourceInfo() {
        return "ID: " + resourceId + ", Name: " + name + ", Region: " + region + 
               ", Cost: $" + costPerHour + "/hr, Status: " + (isRunning ? "Running" : "Stopped");
    }
}

// 2. INHERITANCE - EC2Instance extends CloudResource
class EC2Instance extends CloudResource {
    private String instanceType;
    private String operatingSystem;
    
    public EC2Instance(String resourceId, String name, String region, double costPerHour, 
                      String instanceType, String operatingSystem) {
        super(resourceId, name, region, costPerHour);
        this.instanceType = instanceType;
        this.operatingSystem = operatingSystem;
    }
    
    public String getInstanceType() { return instanceType; }
    public String getOperatingSystem() { return operatingSystem; }
    
    // 3. POLYMORPHISM - Override parent method
    @Override
    public String getResourceInfo() {
        return super.getResourceInfo() + ", Type: " + instanceType + 
               ", OS: " + operatingSystem + " [EC2 Instance]";
    }
}

// 2. INHERITANCE - RDSDatabase extends CloudResource
class RDSDatabase extends CloudResource {
    private String engine;
    private String storageSize;
    
    public RDSDatabase(String resourceId, String name, String region, double costPerHour,
                      String engine, String storageSize) {
        super(resourceId, name, region, costPerHour);
        this.engine = engine;
        this.storageSize = storageSize;
    }
    
    public String getEngine() { return engine; }
    public String getStorageSize() { return storageSize; }
    
    // 3. POLYMORPHISM - Override parent method
    @Override
    public String getResourceInfo() {
        return super.getResourceInfo() + ", Engine: " + engine + 
               ", Storage: " + storageSize + " [RDS Database]";
    }
}

// 4. ABSTRACTION - Abstract class for deployment strategies
abstract class DeploymentManager {
    protected String managerName;
    protected String environment;
    
    public DeploymentManager(String managerName, String environment) {
        this.managerName = managerName;
        this.environment = environment;
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract void deployResource(CloudResource resource);
    
    // Concrete method available to all subclasses
    public void monitorResource(CloudResource resource) {
        System.out.println("🔍 " + managerName + " monitoring " + resource.getName() + 
                         " in " + environment + " environment");
    }
}

// 4. ABSTRACTION - DevOpsEngineer implements abstract method
class DevOpsEngineer extends DeploymentManager {
    private String toolchain;
    
    public DevOpsEngineer(String name, String environment, String toolchain) {
        super(name, environment);
        this.toolchain = toolchain;
    }
    
    @Override
    public void deployResource(CloudResource resource) {
        System.out.println("🚀 DevOps Engineer " + managerName + " deploying " + 
                         resource.getName() + " using " + toolchain + " in " + environment);
        resource.start();
    }
}

// 4. ABSTRACTION - CloudArchitect implements abstract method
class CloudArchitect extends DeploymentManager {
    private String designPattern;
    
    public CloudArchitect(String name, String environment, String designPattern) {
        super(name, environment);
        this.designPattern = designPattern;
    }
    
    @Override
    public void deployResource(CloudResource resource) {
        System.out.println("☁️ Cloud Architect " + managerName + " architecting " + 
                         resource.getName() + " using " + designPattern + " pattern in " + environment);
        resource.start();
    }
}

// MAIN CLASS - Cloud Management System Demo
public class CloudManagementSystem {
    public static void main(String[] args) {
        System.out.println("☁️ === CLOUD RESOURCE MANAGEMENT - OOP DEMO ===\n");
        
        // Creating different cloud resources (Inheritance)
        CloudResource webServer = new EC2Instance("i-1234567890", "WebServer-Prod", 
                                                  "us-east-1", 0.25, "t3.medium", "Amazon Linux 2");
        
        CloudResource database = new RDSDatabase("db-0987654321", "UserDB-Prod", 
                                                "us-east-1", 0.45, "MySQL 8.0", "100GB SSD");
        
        // Polymorphism - same method, different behavior
        System.out.println("📊 POLYMORPHISM DEMO - Resource Information:");
        System.out.println(webServer.getResourceInfo());
        System.out.println(database.getResourceInfo());
        
        // Abstraction - different managers, different deployment approaches
        System.out.println("\n🎯 ABSTRACTION DEMO - Deployment Strategies:");
        DeploymentManager devOps = new DevOpsEngineer("Alex Kumar", "Production", "Jenkins + Docker + K8s");
        DeploymentManager architect = new CloudArchitect("Sarah Chen", "Staging", "Microservices");
        
        devOps.deployResource(webServer);
        architect.deployResource(database);
        
        // Monitoring resources
        System.out.println();
        devOps.monitorResource(webServer);
        architect.monitorResource(database);
        
        // Encapsulation - controlled access and cost management
        System.out.println("\n💰 ENCAPSULATION DEMO - Cost Management:");
        System.out.println("Web Server running: " + webServer.isRunning());
        System.out.println("Current hourly cost: $" + webServer.getCostPerHour());
        
        // Stop resource to save costs
        webServer.stop();
        System.out.println("After stopping - Web Server running: " + webServer.isRunning());
        System.out.println("💡 Cost saved by stopping unused resources!");
        
        // Inheritance demo - accessing parent and child properties
        System.out.println("\n🧬 INHERITANCE DEMO - Specialized Properties:");
        if (webServer instanceof EC2Instance) {
            EC2Instance ec2 = (EC2Instance) webServer;
            System.out.println("EC2 Instance Type: " + ec2.getInstanceType());
            System.out.println("Operating System: " + ec2.getOperatingSystem());
        }
        
        System.out.println("\n✅ All 4 OOP pillars demonstrated with Cloud/DevOps concepts!");
        System.out.println("🔥 Ready for production deployment! 🚀");
    }
}