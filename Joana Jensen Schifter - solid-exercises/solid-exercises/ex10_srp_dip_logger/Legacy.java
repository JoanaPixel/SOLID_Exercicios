import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.List;

interface MessageFormatter {
    String format(String msg);
}

class TimestampFormatter implements MessageFormatter {
    public String format(String msg) {
        return Instant.now() + " - " + msg;
    }
}

interface LogSink {
    void write(String msg) throws IOException;
}

class ConsoleSink implements LogSink {
    public void write(String msg) {
        System.out.println(msg);
    }
}

class FileSink implements LogSink {
    private final String path;
    FileSink(String path) { this.path = path; }

    public void write(String msg) throws IOException {
        try (var fw = new FileWriter(path, true)) {
            fw.write(msg + "\n");
        }
    }
}

class AuditLogger {
    private final MessageFormatter formatter;
    private final List<LogSink> sinks;

    AuditLogger(MessageFormatter formatter, List<LogSink> sinks) {
        this.formatter = formatter;
        this.sinks = sinks;
    }

    void log(String msg) {
        String formatted = formatter.format(msg);
        for (LogSink sink : sinks) {
            try {
                sink.write(formatted);
            } catch (IOException e) {
                e.printStackTrace(); // ou tratar de forma mais elegante
            }
        }
    }
}
