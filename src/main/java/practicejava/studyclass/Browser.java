package practicejava.studyclass;
    public enum Browser {
        CHROME("Google Chrome", "89.0"),
        FIREFOX("Mozilla Firefox", "86.0"),
        SAFARI("Apple Safari");
        private String fullName;
        private String version;
        Browser(String name) {
            this.fullName = name;
            this.version = "Unknown";
        }
        Browser(String name, String version) {
            this.fullName = name;
            this.version = version;
        }
        public String getFullName() {
            return fullName;
        }
        public String getVersion() {
            return version;
        }
    }





