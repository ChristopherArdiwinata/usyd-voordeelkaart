package org.json;

import com.adjust.sdk.Constants;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes6.dex */
public class JSONTokener {
    private long character;
    private long characterPreviousLine;
    private boolean eof;
    private long index;
    private JSONParserConfiguration jsonParserConfiguration;
    private long line;
    private char previous;
    private final Reader reader;
    private boolean usePrevious;

    public JSONTokener(Reader reader) {
        this.reader = reader.markSupported() ? reader : new BufferedReader(reader);
        this.eof = false;
        this.usePrevious = false;
        this.previous = (char) 0;
        this.index = 0L;
        this.character = 1L;
        this.characterPreviousLine = 0L;
        this.line = 1L;
    }

    private void decrementIndexes() {
        this.index--;
        char c11 = this.previous;
        if (c11 == '\r' || c11 == '\n') {
            this.line--;
            this.character = this.characterPreviousLine;
        } else {
            long j11 = this.character;
            if (j11 > 0) {
                this.character = j11 - 1;
            }
        }
    }

    public static int dehexchar(char c11) {
        if (c11 >= '0' && c11 <= '9') {
            return c11 - '0';
        }
        if (c11 >= 'A' && c11 <= 'F') {
            return c11 - '7';
        }
        if (c11 < 'a' || c11 > 'f') {
            return -1;
        }
        return c11 - 'W';
    }

    private void incrementIndexes(int i11) {
        if (i11 > 0) {
            this.index++;
            if (i11 == 13) {
                this.line++;
                this.characterPreviousLine = this.character;
                this.character = 0L;
            } else {
                if (i11 != 10) {
                    this.character++;
                    return;
                }
                if (this.previous != '\r') {
                    this.line++;
                    this.characterPreviousLine = this.character;
                }
                this.character = 0L;
            }
        }
    }

    public void back() throws JSONException {
        if (this.usePrevious || this.index <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        decrementIndexes();
        this.usePrevious = true;
        this.eof = false;
    }

    public void close() throws IOException {
        Reader reader = this.reader;
        if (reader != null) {
            reader.close();
        }
    }

    public boolean end() {
        return this.eof && !this.usePrevious;
    }

    public JSONParserConfiguration getJsonParserConfiguration() {
        return this.jsonParserConfiguration;
    }

    protected char getPrevious() {
        return this.previous;
    }

    public boolean more() throws JSONException {
        if (this.usePrevious) {
            return true;
        }
        try {
            this.reader.mark(1);
            try {
                if (this.reader.read() <= 0) {
                    this.eof = true;
                    return false;
                }
                this.reader.reset();
                return true;
            } catch (IOException e11) {
                throw new JSONException("Unable to read the next character from the stream", e11);
            }
        } catch (IOException e12) {
            throw new JSONException("Unable to preserve stream position", e12);
        }
    }

    public char next() throws JSONException {
        int i11;
        if (this.usePrevious) {
            this.usePrevious = false;
            i11 = this.previous;
        } else {
            try {
                i11 = this.reader.read();
            } catch (IOException e11) {
                throw new JSONException(e11);
            }
        }
        if (i11 <= 0) {
            this.eof = true;
            return (char) 0;
        }
        incrementIndexes(i11);
        char c11 = (char) i11;
        this.previous = c11;
        return c11;
    }

    public char nextClean() throws JSONException {
        char next;
        do {
            next = next();
            if (next == 0) {
                break;
            }
        } while (next <= ' ');
        return next;
    }

    Object nextSimpleValue(char c11) {
        JSONParserConfiguration jSONParserConfiguration = this.jsonParserConfiguration;
        if (jSONParserConfiguration != null && jSONParserConfiguration.isStrictMode() && c11 == '\'') {
            throw syntaxError("Strict mode error: Single quoted strings are not allowed");
        }
        if (c11 == '\"' || c11 == '\'') {
            return nextString(c11);
        }
        StringBuilder sb2 = new StringBuilder();
        while (c11 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c11) < 0) {
            sb2.append(c11);
            c11 = next();
        }
        if (!this.eof) {
            back();
        }
        String strTrim = sb2.toString().trim();
        if ("".equals(strTrim)) {
            throw syntaxError("Missing value");
        }
        Object objStringToValue = JSONObject.stringToValue(strTrim);
        JSONParserConfiguration jSONParserConfiguration2 = this.jsonParserConfiguration;
        if (jSONParserConfiguration2 != null && jSONParserConfiguration2.isStrictMode() && (objStringToValue instanceof String)) {
            throw syntaxError(String.format("Strict mode error: Value '%s' is not surrounded by quotes", objStringToValue));
        }
        return objStringToValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cf, code lost:
    
        throw syntaxError("Unterminated string. Character with int code " + ((int) r1) + " is not allowed within a quoted string.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String nextString(char r7) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.JSONTokener.nextString(char):java.lang.String");
    }

    public String nextTo(char c11) throws JSONException {
        char next;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            next = next();
            if (next == c11 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            sb2.append(next);
        }
        if (next != 0) {
            back();
        }
        return sb2.toString().trim();
    }

    public Object nextValue() throws JSONException {
        char cNextClean = nextClean();
        if (cNextClean == '[') {
            back();
            try {
                return new JSONArray(this, this.jsonParserConfiguration);
            } catch (StackOverflowError e11) {
                throw new JSONException("JSON Array or Object depth too large to process.", e11);
            }
        }
        if (cNextClean != '{') {
            return nextSimpleValue(cNextClean);
        }
        back();
        try {
            return new JSONObject(this, this.jsonParserConfiguration);
        } catch (StackOverflowError e12) {
            throw new JSONException("JSON Array or Object depth too large to process.", e12);
        }
    }

    public void setJsonParserConfiguration(JSONParserConfiguration jSONParserConfiguration) {
        this.jsonParserConfiguration = jSONParserConfiguration;
    }

    public char skipTo(char c11) throws JSONException {
        char next;
        try {
            long j11 = this.index;
            long j12 = this.character;
            long j13 = this.line;
            this.reader.mark(1000000);
            do {
                next = next();
                if (next == 0) {
                    this.reader.reset();
                    this.index = j11;
                    this.character = j12;
                    this.line = j13;
                    return (char) 0;
                }
            } while (next != c11);
            this.reader.mark(1);
            back();
            return next;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONException syntaxError(String str) {
        return new JSONException(str + toString());
    }

    public String toString() {
        return " at " + this.index + " [character " + this.character + " line " + this.line + "]";
    }

    public JSONException syntaxError(String str, Throwable th2) {
        return new JSONException(str + toString(), th2);
    }

    public String nextTo(String str) throws JSONException {
        char next;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            next = next();
            if (str.indexOf(next) >= 0 || next == 0 || next == '\n' || next == '\r') {
                break;
            }
            sb2.append(next);
        }
        if (next != 0) {
            back();
        }
        return sb2.toString().trim();
    }

    public char next(char c11) throws JSONException {
        char next = next();
        if (next == c11) {
            return next;
        }
        if (next > 0) {
            throw syntaxError("Expected '" + c11 + "' and instead saw '" + next + "'");
        }
        throw syntaxError("Expected '" + c11 + "' and instead saw ''");
    }

    public JSONTokener(InputStream inputStream) {
        this(new InputStreamReader(inputStream, Charset.forName(Constants.ENCODING)));
    }

    public JSONTokener(String str) {
        this(new StringReader(str));
    }

    public String next(int i11) throws JSONException {
        if (i11 == 0) {
            return "";
        }
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = next();
            if (end()) {
                throw syntaxError("Substring bounds error");
            }
        }
        return new String(cArr);
    }
}
