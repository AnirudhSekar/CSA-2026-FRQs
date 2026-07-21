import java.util.ArrayList;

public class Attendance
{
    /* The students enrolled in a history course */
    private ArrayList<CourseRecord> historyList;
    /* The students enrolled in a math course */
    private ArrayList<CourseRecord> mathList;
    /**
     * Returns the number of students who are enrolled in both
     * the history course and the math course but have more
     * absences in the history course than the math course
     * Preconditions:
     * No student ID appears multiple times in historyList.
     * No student ID appears multiple times in mathList.
     * historyList and mathList do not contain any null elements.
     * Postcondition:
     * historyList and mathList are unchanged.
     */
    public int moreHistoryThanMathAbsences()
    {   int res = 0;
        for (int i = 0; i < historyList.size(); i++) {
            CourseRecord hs = historyList.get(i);
            for (int j = 0; j < mathList.size(); j++) {
                CourseRecord ms = mathList.get(j);
                if (hs.getStudentID().equals(ms.getStudentID()) && hs.getAbsences() > ms.getAbsences()) {
                    res++;
                }
            }
        }
        return res;
    }
/* There may be instance variables, constructors, and methods
that are not shown. */
}

