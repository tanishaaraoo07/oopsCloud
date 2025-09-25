# ☁️ Cloud Resource Management System - OOP Demo

A Java application demonstrating all 4 Object-Oriented Programming pillars through a real-world Cloud/DevOps scenario.

## 🎯 Project Overview
This project showcases OOP principles by building a Cloud Resource Management System that handles AWS EC2 instances, RDS databases, and different deployment strategies.

## 🔥 OOP Pillars Demonstrated

### 🔒 **Encapsulation**
- Private fields for cloud resource data (cost, region, status)
- Controlled access through getters and setters
- Data security and validation

### 🧬 **Inheritance** 
- `EC2Instance` and `RDSDatabase` extend base `CloudResource` class
- Code reusability and hierarchical structure
- Specialized properties for different resource types

### 🎭 **Polymorphism**
- Method overriding in `getResourceInfo()`
- Same interface, different behaviors
- Runtime method resolution

### 🎨 **Abstraction**
- Abstract `DeploymentManager` class
- Different implementations for DevOps Engineers and Cloud Architects
- Hide complex deployment logic

## 🛠️ Technologies Used
- **Language:** Java
- **Concepts:** OOP, Cloud Computing, DevOps
- **Architecture:** Clean Code, SOLID principles

## 🚀 How to Run
```bash
# Compile
javac src/CloudManagementSystem.java

# Run
java -cp src CloudManagementSystem