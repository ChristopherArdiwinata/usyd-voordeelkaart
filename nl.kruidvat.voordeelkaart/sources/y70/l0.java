package y70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Ly70/l0;", "Ly70/a;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "position", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(I)I", "", "k", "()B", "", "f", "()Z", "J", "()I", "", "expected", "Ll30/j0;", "m", "(C)V", "j", "()Ljava/lang/String;", "keyToMatch", "isLenient", "E", "(Ljava/lang/String;Z)Ljava/lang/String;", "e", "Ljava/lang/String;", "R", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class l0 extends JsonReader {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String source;

    public l0(String source) {
        kotlin.jvm.internal.s.i(source, "source");
        this.source = source;
    }

    @Override // y70.JsonReader
    public String E(String keyToMatch, boolean isLenient) {
        kotlin.jvm.internal.s.i(keyToMatch, "keyToMatch");
        int i11 = this.currentPosition;
        try {
            if (k() == 6 && kotlin.jvm.internal.s.e(G(isLenient), keyToMatch)) {
                v();
                if (k() == 5) {
                    return G(isLenient);
                }
            }
            return null;
        } finally {
            this.currentPosition = i11;
            v();
        }
    }

    @Override // y70.JsonReader
    public int H(int position) {
        if (position < C().length()) {
            return position;
        }
        return -1;
    }

    @Override // y70.JsonReader
    public int J() {
        char cCharAt;
        int i11 = this.currentPosition;
        if (i11 == -1) {
            return i11;
        }
        String strC = C();
        while (i11 < strC.length() && ((cCharAt = strC.charAt(i11)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i11++;
        }
        this.currentPosition = i11;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y70.JsonReader
    /* JADX INFO: renamed from: R, reason: from getter and merged with bridge method [inline-methods] */
    public String C() {
        return this.source;
    }

    @Override // y70.JsonReader
    public boolean f() {
        int i11 = this.currentPosition;
        if (i11 == -1) {
            return false;
        }
        String strC = C();
        while (i11 < strC.length()) {
            char cCharAt = strC.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i11;
                return D(cCharAt);
            }
            i11++;
        }
        this.currentPosition = i11;
        return false;
    }

    @Override // y70.JsonReader
    public String j() {
        m('\"');
        int i11 = this.currentPosition;
        int iN0 = x60.r.n0(C(), '\"', i11, false, 4, null);
        if (iN0 != -1) {
            for (int i12 = i11; i12 < iN0; i12++) {
                if (C().charAt(i12) == '\\') {
                    return r(C(), this.currentPosition, i12);
                }
            }
            this.currentPosition = iN0 + 1;
            String strSubstring = C().substring(i11, iN0);
            kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
            return strSubstring;
        }
        s();
        String strC = b.c((byte) 1);
        int i13 = this.currentPosition;
        JsonReader.z(this, "Expected " + strC + ", but had '" + ((i13 == C().length() || i13 < 0) ? "EOF" : String.valueOf(C().charAt(i13))) + "' instead", i13, null, 4, null);
        throw new KotlinNothingValueException();
    }

    @Override // y70.JsonReader
    public byte k() {
        String strC = C();
        int i11 = this.currentPosition;
        while (i11 != -1 && i11 < strC.length()) {
            int i12 = i11 + 1;
            char cCharAt = strC.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i12;
                return b.a(cCharAt);
            }
            i11 = i12;
        }
        this.currentPosition = strC.length();
        return (byte) 10;
    }

    @Override // y70.JsonReader
    public void m(char expected) {
        if (this.currentPosition == -1) {
            P(expected);
        }
        String strC = C();
        int i11 = this.currentPosition;
        while (i11 < strC.length()) {
            int i12 = i11 + 1;
            char cCharAt = strC.charAt(i11);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.currentPosition = i12;
                if (cCharAt == expected) {
                    return;
                } else {
                    P(expected);
                }
            }
            i11 = i12;
        }
        this.currentPosition = -1;
        P(expected);
    }
}
