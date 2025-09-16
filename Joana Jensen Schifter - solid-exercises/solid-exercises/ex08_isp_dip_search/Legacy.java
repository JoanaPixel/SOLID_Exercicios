import java.util.*;

interface SearchEngine {
    List<String> index(String path);
    List<String> query(String q);
    void warmupCache();
    void rebuildAll();
}

