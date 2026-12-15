package ex5;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Writer;

/** Writes CSV lines to an output destination (System.out by default). */
public class CsvWriter {

	private final PrintWriter out;
	private final CsvFormatter formatter = new CsvFormatter();

	public CsvWriter() {
		this(System.out);
	}

	public CsvWriter(PrintStream out) {
		this.out = new PrintWriter(out, true);
	}

	public CsvWriter(Writer out) {
		this.out = new PrintWriter(out, true);
	}

	public void write(String[][] lines) {
		for (String[] fields : lines)
			out.println(formatter.formatLine(fields));
		out.flush();
	}
}
