package Builder.Example2;

public class Course {
    private final String courseName;
    private final String instructor;
    private final int durationHours;
    private final boolean certificate;
    private final String language;
    private final String level;

    private Course(CourseBuilder builder) {
       this.courseName = builder.courseName;
       this.instructor = builder.instructor;
       this.durationHours =builder.durationHours;
       this.certificate = builder.certificate;
       this.language = builder.language;
       this.level = builder.level;

    }




    private static class CourseBuilder {
        private  String courseName;
        private  String instructor;
        private  int durationHours;
        private  boolean certificate;
        private  String language;
        private  String level;

        public CourseBuilder setCourseName(String courseName) {
            this.courseName = courseName;
            return this;

        }

        public CourseBuilder setInstructor(String instructor) {
            this.instructor = instructor;
            return this;

        }
        public CourseBuilder setDurationHours(int durationHours) {
            this.durationHours = durationHours;
            return this;
        }
        public CourseBuilder setCertificate(boolean certificate) {
            this.certificate = certificate;
            return this;

        }

    public CourseBuilder setLanguage(String language) {
        this.language = language;
        return this;
        }
        public CourseBuilder setLevel(String level) {
            this.level = level;
            return this;

        }
        public Course build() {
            return new Course(this);

        }
    }


}
