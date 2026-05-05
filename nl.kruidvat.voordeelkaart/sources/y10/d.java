package y10;

import android.util.Log;
import com.tom_roush.fontbox.type1.DamagedFontException;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import y10.a;

/* JADX INFO: compiled from: Type1Lexer.java */
/* JADX INFO: loaded from: classes5.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f88596a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88598c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f88597b = i(null);

    d(byte[] bArr) throws IOException {
        this.f88596a = ByteBuffer.wrap(bArr);
    }

    private char a() throws IOException {
        try {
            return (char) this.f88596a.get();
        } catch (BufferUnderflowException unused) {
            throw new IOException("Premature end of buffer reached");
        }
    }

    private a e(int i11) throws IOException {
        try {
            this.f88596a.get();
            byte[] bArr = new byte[i11];
            this.f88596a.get(bArr);
            return new a(bArr, a.f88568m);
        } catch (BufferUnderflowException unused) {
            throw new IOException("Premature end of buffer reached");
        }
    }

    private String f() throws IOException {
        char cA;
        StringBuilder sb2 = new StringBuilder();
        while (this.f88596a.hasRemaining() && (cA = a()) != '\r' && cA != '\n') {
            sb2.append(cA);
        }
        return sb2.toString();
    }

    private String g() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (this.f88596a.hasRemaining()) {
            this.f88596a.mark();
            char cA = a();
            if (Character.isWhitespace(cA) || cA == '(' || cA == ')' || cA == '<' || cA == '>' || cA == '[' || cA == ']' || cA == '{' || cA == '}' || cA == '/' || cA == '%') {
                this.f88596a.reset();
                break;
            }
            sb2.append(cA);
        }
        if (sb2.length() == 0) {
            return null;
        }
        return sb2.toString();
    }

    private a h() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        while (this.f88596a.hasRemaining()) {
            char cA = a();
            if (cA == '\n' || cA == '\r') {
                sb2.append("\n");
            } else if (cA == '\\') {
                char cA2 = a();
                if (cA2 == '(') {
                    sb2.append('(');
                } else if (cA2 == ')') {
                    sb2.append(')');
                } else if (cA2 == '\\') {
                    sb2.append('\\');
                } else if (cA2 == 'b') {
                    sb2.append('\b');
                } else if (cA2 == 'f') {
                    sb2.append('\f');
                } else if (cA2 == 'n' || cA2 == 'r') {
                    sb2.append("\n");
                } else if (cA2 == 't') {
                    sb2.append('\t');
                }
                if (Character.isDigit(cA2)) {
                    try {
                        sb2.append((char) Integer.parseInt(String.valueOf(new char[]{cA2, a(), a()}), 8));
                    } catch (NumberFormatException e11) {
                        throw new IOException(e11);
                    }
                } else {
                    continue;
                }
            } else if (cA == '(') {
                this.f88598c++;
                sb2.append('(');
            } else if (cA != ')') {
                sb2.append(cA);
            } else {
                if (this.f88598c == 0) {
                    return new a(sb2.toString(), a.f88559d);
                }
                sb2.append(')');
                this.f88598c--;
            }
        }
        return null;
    }

    private a i(a aVar) throws IOException {
        boolean z11;
        do {
            z11 = false;
            while (this.f88596a.hasRemaining()) {
                char cA = a();
                if (cA == '%') {
                    f();
                } else {
                    if (cA == '(') {
                        return h();
                    }
                    if (cA == ')') {
                        throw new IOException("unexpected closing parenthesis");
                    }
                    if (cA == '[') {
                        return new a(cA, a.f88564i);
                    }
                    if (cA == '{') {
                        return new a(cA, a.f88566k);
                    }
                    if (cA == ']') {
                        return new a(cA, a.f88565j);
                    }
                    if (cA == '}') {
                        return new a(cA, a.f88567l);
                    }
                    if (cA == '/') {
                        String strG = g();
                        if (strG != null) {
                            return new a(strG, a.f88561f);
                        }
                        throw new DamagedFontException("Could not read token at position " + this.f88596a.position());
                    }
                    if (cA == '<') {
                        if (a() == cA) {
                            return new a("<<", a.f88569n);
                        }
                        ByteBuffer byteBuffer = this.f88596a;
                        byteBuffer.position(byteBuffer.position() - 1);
                        return new a(cA, a.f88560e);
                    }
                    if (cA == '>') {
                        if (a() == cA) {
                            return new a(">>", a.f88570o);
                        }
                        ByteBuffer byteBuffer2 = this.f88596a;
                        byteBuffer2.position(byteBuffer2.position() - 1);
                        return new a(cA, a.f88560e);
                    }
                    if (!Character.isWhitespace(cA)) {
                        if (cA != 0) {
                            ByteBuffer byteBuffer3 = this.f88596a;
                            byteBuffer3.position(byteBuffer3.position() - 1);
                            a aVarJ = j();
                            if (aVarJ != null) {
                                return aVarJ;
                            }
                            String strG2 = g();
                            if (strG2 == null) {
                                throw new DamagedFontException("Could not read token at position " + this.f88596a.position());
                            }
                            if (!strG2.equals("RD") && !strG2.equals("-|")) {
                                return new a(strG2, a.f88560e);
                            }
                            if (aVar == null || aVar.d() != a.f88563h) {
                                throw new IOException("expected INTEGER before -| or RD");
                            }
                            return e(aVar.f());
                        }
                        Log.w("PdfBox-Android", "NULL byte in font, skipped");
                    }
                    z11 = true;
                }
            }
        } while (z11);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094 A[LOOP:1: B:31:0x008e->B:33:0x0094, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private y10.a j() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y10.d.j():y10.a");
    }

    public a b() throws IOException {
        a aVar = this.f88597b;
        this.f88597b = i(aVar);
        return aVar;
    }

    public boolean c(a.EnumC1307a enumC1307a) {
        a aVar = this.f88597b;
        return aVar != null && aVar.d() == enumC1307a;
    }

    public a d() {
        return this.f88597b;
    }
}
