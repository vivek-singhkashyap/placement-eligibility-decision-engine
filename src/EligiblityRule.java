public abstract class EligiblityRule{

   public abstract String getRuleName();
   
   public abstract boolean check(Candidate candidate, Job job);
}