package Task1;

public final class ImmutableClass {
    private final String name;
    private final MutableClass mutableClass;

    public ImmutableClass(MutableClass mutableClass, String name) {
        this.mutableClass = new MutableClass(mutableClass.getName());
        this.name = name;
    }

    public MutableClass getMutableClass() {
        return new MutableClass(this.mutableClass.getName());
    }

    public String getName() {
        return name;
    }
}
