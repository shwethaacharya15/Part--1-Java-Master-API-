package JAVA;

interface TestAutomationTool {
    void startTest(); // abstract by default
    void stopTest();
}

class SeleniumTool implements TestAutomationTool {
    public void startTest() {
        System.out.println("Selenium test started ");
    }

    public void stopTest() {
        System.out.println("Selenium test stopped ");
    }
}

class PlaywrightTool implements TestAutomationTool {
    public void startTest() {
        System.out.println("Playwright test started ");
    }

    public void stopTest() {
        System.out.println("Playwright test stopped ");
    }
}

public class Interface {
    public static void main(String[] args) {
        TestAutomationTool tool;

        tool = new SeleniumTool();
        tool.startTest();
        tool.stopTest();

        tool = new PlaywrightTool();
        tool.startTest();
        tool.stopTest();
    }
}

