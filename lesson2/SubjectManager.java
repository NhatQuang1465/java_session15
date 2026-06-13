package lesson2;

import java.util.ArrayList;

public class SubjectManager<T> {

    private ArrayList<T> subjects = new ArrayList<>();

    public void addSubject(T subject) {
        subjects.add(subject);
    }

    public void displaySubjects() {

        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống!");
            return;
        }

        for (T item : subjects) {
            System.out.println(item);
        }
    }

    public boolean removeSubject(String code) {

        for (int i = 0; i < subjects.size(); i++) {

            Subject subject = (Subject) subjects.get(i);

            if (subject.getCode().equalsIgnoreCase(code)) {
                subjects.remove(i);
                return true;
            }
        }

        return false;
    }

    public void searchByName(String name) {

        boolean found = false;

        for (T item : subjects) {

            Subject subject = (Subject) item;

            if (subject.getName().toLowerCase()
                    .contains(name.toLowerCase())) {

                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học phù hợp");
        }
    }

    public void filterByCredits() {

        boolean found = false;

        for (T item : subjects) {

            Subject subject = (Subject) item;

            if (subject.getCredits() > 3) {
                System.out.println(subject);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có môn học nào có số tín chỉ > 3");
        }
    }
}