package note.access;

import note.core.Note;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class dataAccessLayer {

    private static final String SERVER_URL = "http://localhost:3000/note-project"; // hvilken local host egentlig? 
    private URI uri;

    private void connect(String endpoint) {
        try {
            if (uri == null) {
                this.uri = new URI(SERVER_URL);
            }
            URL url = new URL(uri.toString() + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
        } catch (Exception e) {
            System.out.println("URI not found or failed to connect");
            this.uri = null;
        }
    }

    
    

}
