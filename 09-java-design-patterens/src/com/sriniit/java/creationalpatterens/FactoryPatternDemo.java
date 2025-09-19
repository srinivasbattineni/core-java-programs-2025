package com.sriniit.java.creationalpatterens;

// Product
interface Notification {
	void notifyUser();
}

// Concrete products
class EmailNotification implements Notification {
	public void notifyUser() {
		System.out.println("Email sent");
	}
}

class SMSNotification implements Notification {
	public void notifyUser() {
		System.out.println("SMS sent");
	}
}

// Creator
abstract class NotificationFactory {
	public abstract Notification create();
}

class EmailFactory extends NotificationFactory {
	public Notification create() {
		return new EmailNotification();
	}
}

class SMSFactory extends NotificationFactory {
	public Notification create() {
		return new SMSNotification();
	}
}

// Usage
public class FactoryPatternDemo {
	public static void main(String[] args) {
		NotificationFactory f = new EmailFactory();
		Notification n = f.create();
		n.notifyUser();
	}
}
