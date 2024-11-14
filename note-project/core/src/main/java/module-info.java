module note.core {
    requires transitive com.google.gson;
    requires transitive jakarta.persistence;

    exports note.core;
    exports note.serializers;

    opens note.core to com.google.gson;
}
