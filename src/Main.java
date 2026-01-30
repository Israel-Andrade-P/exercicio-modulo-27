void main() {
    Phone phone = (Phone) instantiateWithConstructor(Phone.class, "iPhone14");
    setListField(Phone.class, phone);
    iterateThroughReflection(getContactField(Phone.class,"contacts"), phone);
}

public static Object instantiateWithConstructor(Class<?> clazz, Object... parameters)  {
    try {
        Class<?>[] types = new Class<?>[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            types[i] = parameters[i].getClass();
        }
        Constructor<?> constructor = clazz.getConstructor(types);
        return constructor.newInstance(parameters);
    }catch (Exception e) {e.printStackTrace();}
    return null;
}

public static void setListField(Class<?> clazz, Object obj) {
    try {
        List<String> newContacts = new ArrayList<>();
        newContacts.add("Alice");
        newContacts.add("Karl");
        Field contactField = clazz.getDeclaredField("contacts");
        contactField.setAccessible(true);
        contactField.set(obj, newContacts);
    }catch (Exception e) {e.printStackTrace();}
}

public static void iterateThroughReflection(Field field, Object obj) {
    try {
        field.setAccessible(true);
        Object objList = field.get(obj);
        Method sizeMethod = objList.getClass().getMethod("size");
        Method getMethod = objList.getClass().getMethod("get", int.class);

        int size = (int) sizeMethod.invoke(objList);

        for (int i = 0; i < size; i++) {
            Object element = getMethod.invoke(objList, i);
            System.out.println(element);
        }

    }catch (Exception e) {e.printStackTrace();}
}

public static Field getContactField(Class<?> clazz, String fieldName) {
    try {
        return clazz.getDeclaredField(fieldName);
    }catch (Exception e) {e.printStackTrace();}
    return null;
}