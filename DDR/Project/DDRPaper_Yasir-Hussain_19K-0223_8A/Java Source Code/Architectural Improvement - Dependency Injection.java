// DDR Project
// Section 8A
// ---> Group Members
// Hammad Shakeel 		20K-0368
// Yasir Hussain 		19K-0223
// Muhammad Usama 		20K-0190

// Service interface
interface CodeSmellService {
    void detectAndRefactorCodeSmell(String code);
}

// Service implementation using dependency injection
class CodeSmellServiceImpl implements CodeSmellService {
    private CodeSmellDetectionStrategy detectionStrategy;

    public CodeSmellServiceImpl(CodeSmellDetectionStrategy detectionStrategy) {
        this.detectionStrategy = detectionStrategy;
    }

    @Override
    public void detectAndRefactorCodeSmell(String code) {
        // Detect code smell
        detectionStrategy.detectCodeSmell(code);

        // Refactor code smell
        System.out.println("Refactoring code smell...");
    }
}

// Client code using dependency injection
public class Main {
    public static void main(String[] args) {
        // Dependency injection
        CodeSmellDetectionStrategy strategy = new MachineLearningDetectionStrategy();
        CodeSmellService service = new CodeSmellServiceImpl(strategy);

        // Usage
        service.detectAndRefactorCodeSmell("Sample code snippet");
    }
}
