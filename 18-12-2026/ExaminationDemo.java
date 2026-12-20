
class Examination {
    void calculateResult() {
        System.out.println("General examination result");
    }
}

class TheoryExamination extends Examination {
    @Override
    void calculateResult() {
        double result = (80 * 0.8) + (70 * 0.2);
        System.out.println("Theory Result: " + result);
    }
}

class PracticalExamination extends Examination {
    @Override
    void calculateResult() {
        double result = (90 * 0.6) + (80 * 0.4);
        System.out.println("Practical Result: " + result);
    }
}

class ProjectExamination extends Examination {
    @Override
    void calculateResult() {
        double result = (85 * 0.7) + (90 * 0.3);
        System.out.println("Project Result: " + result);
    }
}

class ExaminationDemo {
    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(),
            new PracticalExamination(),
            new ProjectExamination()
        };

        for (Examination e : exams) {
            e.calculateResult();
        }
    }
}
