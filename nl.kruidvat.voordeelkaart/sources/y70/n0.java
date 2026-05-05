package y70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: compiled from: CommentLexers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ly70/n0;", "Ly70/l0;", "", "source", "<init>", "(Ljava/lang/String;)V", "", "k", "()B", "", "f", "()Z", "", "expected", "Ll30/j0;", "m", "(C)V", "F", "", "J", "()I", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(String source) {
        super(source);
        kotlin.jvm.internal.s.i(source, "source");
    }

    @Override // y70.JsonReader
    public byte F() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ;
        return b.a(strC.charAt(iJ));
    }

    @Override // y70.l0, y70.JsonReader
    public int J() {
        int i11;
        int iN0 = this.currentPosition;
        if (iN0 == -1) {
            return iN0;
        }
        String strC = C();
        while (iN0 < strC.length()) {
            char cCharAt = strC.charAt(iN0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i11 = iN0 + 1) >= strC.length()) {
                    break;
                }
                char cCharAt2 = strC.charAt(i11);
                if (cCharAt2 == '*') {
                    int iO0 = x60.r.o0(strC, "*/", iN0 + 2, false, 4, null);
                    if (iO0 == -1) {
                        this.currentPosition = strC.length();
                        JsonReader.z(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new KotlinNothingValueException();
                    }
                    iN0 = iO0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iN0 = x60.r.n0(strC, '\n', iN0 + 2, false, 4, null);
                    iN0 = iN0 == -1 ? strC.length() : iN0 + 1;
                }
            }
        }
        this.currentPosition = iN0;
        return iN0;
    }

    @Override // y70.l0, y70.JsonReader
    public boolean f() {
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            return false;
        }
        return D(C().charAt(iJ));
    }

    @Override // y70.l0, y70.JsonReader
    public byte k() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.currentPosition = iJ + 1;
        return b.a(strC.charAt(iJ));
    }

    @Override // y70.l0, y70.JsonReader
    public void m(char expected) {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            this.currentPosition = -1;
            P(expected);
        }
        char cCharAt = strC.charAt(iJ);
        this.currentPosition = iJ + 1;
        if (cCharAt == expected) {
            return;
        }
        P(expected);
    }
}
