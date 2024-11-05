package note.access;

import note.core.Note;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class dataAccessLayer {
    private static final String SERVER_URL = "http://localhost:8080/note-project"; // hvilken local host egentlig? 
    private final Gson gson = new Gson();
    
}
