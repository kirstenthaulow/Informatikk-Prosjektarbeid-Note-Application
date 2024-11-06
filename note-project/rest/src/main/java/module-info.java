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
    requires com.google.gson; 
    requires java.net.http;
    requires transitive note.core;
    requires spring.web;
    requires spring.webmvc;

    //opens note.rest to ALLUNNAMED;
    //opens note.rest.exceptions to ALLUNNAMED;

    exports note.rest;
    opens note.rest to spring.core, spring.beans, spring.context;
    
    
}
