import java.util.List;

class AutocompleteService {
    private final QueryEnhine engine;

    AutocompleteService(QueryEnhine engine) {
        this.engine = engine;
    }

    List<String> suggest(String prefix) {
        return engine.query(prefix + "*"); // sem side-effects!
    }
}
