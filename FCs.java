class FCs {
    private String surname;
    private String name;
    private String patronymic;

    public FCs(String surname, String name, String patronymic) {
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
    }

    public static FCs FullName(String surname, String name, String patronymic) {
        return new FCs(surname, name, patronymic);
    }

    public static FCs SurnameAndName(String surname, String name) {
        return new FCs(surname, name, null);
    }

    public static FCs NameAndPatronymic(String name, String patronymic) {
        return new FCs(null, name, patronymic);
    }

    public static FCs SurnameAndPatronymic(String surname, String patronymic) {
        return new FCs(surname, null, patronymic);
    }

    public static FCs Name(String name) {
        return new FCs(null, name, null);
    }

    public static FCs surname(String surname) {
        return new FCs(surname, null, null);
    }

    public static FCs patronymic(String patronymic) {
        return new FCs(null, null, patronymic);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        if (surname != null) {
            result.append(surname);
        }

        if (name != null) {
            if (result.length() > 0)
                result.append(" ");
            result.append(name);
        }

        if (patronymic != null) {
            if (result.length() > 0)
                result.append(" ");
            result.append(patronymic);
        }

        return result.toString();
    }
}
