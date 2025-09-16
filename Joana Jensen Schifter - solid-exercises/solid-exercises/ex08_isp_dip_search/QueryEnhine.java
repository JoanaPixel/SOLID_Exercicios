import java.util.List;

interface QueryEnhine {
    List<String> query(String q);
}

interface Indexer {
    List<String> index(String path);
}

interface MaintenanceOps {
    void warmupCache();
    void rebuildAll();
}
