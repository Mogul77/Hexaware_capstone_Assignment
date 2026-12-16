
class learners_search {
public static void main(String[] args) {
// Student dataset
String[] students = {
"Arun", "Bala", "Karthik", "Manoj", "Ravi"
};
// Student we want to find
String searchName = "Manoj";
boolean found = false;
// Search each student
for (int i = 0; i < students.length; i++) {
if (students[i].equalsIgnoreCase(searchName)) {
System.out.println("Student Found!");
System.out.println("Name: " + students[i]);
System.out.println("Position: " + i);
found = true;
break;
}
}
// If student is not found
if (found == false) {
System.out.println("Student Not Found!");
}
}
}