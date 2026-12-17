public class GraduationYearRule extends EligiblityRule {
    @Override
    public String getRuleName() {
        return "Graduation Year";
    }


    @Override
    public boolean check(Candidate candidate, Job job) {
        return candidate.getGraduationYear() == job.getRequiredGraduationYear();
    }
}