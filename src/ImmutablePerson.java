public final class ImmutablePerson {

    private final String name;
    private final int age;
    private final MutableData data;

    public ImmutablePerson(final String name, final int age, final MutableData data) {
        this.name = name;
        this.age = age;
        this.data = new MutableData(data.getValue());
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public MutableData getData() {
        return new MutableData(data.getValue());
    }
}