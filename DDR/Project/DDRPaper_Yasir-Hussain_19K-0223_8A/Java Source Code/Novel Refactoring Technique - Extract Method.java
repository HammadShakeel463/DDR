// DDR Project
// Section 8A
// ---> Group Members
// Hammad Shakeel 		20K-0368
// Yasir Hussain 		19K-0223
// Muhammad Usama 		20K-0190

// Original class with a long method
class OriginalClass {
    public void longMethod() {
        // Long and complex code here
        System.out.println("Long method executing...");
    }
}

// Refactored class after applying Extract Method refactoring
class RefactoredClass {
    public void extractedMethod() {
        // Extracted method containing a part of the original long method
        System.out.println("Extracted method executing...");
    }

    public void remainingMethod() {
        // Remaining part of the original long method
        System.out.println("Remaining method executing...");
    }
}

// Client code
public class Main {
    public static void main(String[] args) {
        // Before refactoring
        OriginalClass original = new OriginalClass();
        original.longMethod();

        // After refactoring
        RefactoredClass refactored = new RefactoredClass();
        refactored.extractedMethod();
        refactored.remainingMethod();
    }
}
