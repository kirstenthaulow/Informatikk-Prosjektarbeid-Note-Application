module note.rest {
    requires spring.boot;
    requires spring.boot.autoconfigure;
    requires spring.beans;
    requires spring.core;
    requires spring.context;
    requires spring.data.rest.core;
    requires spring.data.commons;
    requires spring.data.jpa;
    requires jakarta.persistence;
    requires transitive spring.web;
    requires transitive spring.webmvc;

    requires transitive note.core;

    opens rest to spring.beans, spring.context, spring.web, spring.core;
    opens rest.exceptions to spring.beans, spring.context, spring.web, spring.core;
    opens note.core to spring.core, spring.beans, spring.context;
    exports rest;
}
