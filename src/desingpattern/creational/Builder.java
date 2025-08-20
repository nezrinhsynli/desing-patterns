package desingpattern.creational;

public class Builder {

    private String name;
    private String surname;

    public static class DataBuilder {
        private String name;
        private String surname;

        public DataBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DataBuilder surname(String surname) {
            this.surname = surname;
            return this;
        }

        public Builder builder() {
            Builder builder = new Builder();
            builder.name = name;
            builder.surname = surname;
            return builder;
        }
    }

    public String toString() {
        return name + " " + surname;
    }

    public static void main(String[] args) {
        Builder builder = new DataBuilder().name("Nezrin").surname("Huseynli").builder();
    }

}
