package x70;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.t0;
import kotlinx.serialization.json.internal.JsonDecodingException;
import w70.r0;
import y70.l0;

/* JADX INFO: compiled from: JsonElement.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0011\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0014\u001a\u00020\u0002*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u0015\u0010\u0018\u001a\u00020\u0015*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001c\u001a\u00020\u0019*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0015\u0010 \u001a\u00020\u001d*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u0015\u0010$\u001a\u00020!*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010#\"\u0017\u0010'\u001a\u0004\u0018\u00010!*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u0017\u0010*\u001a\u0004\u0018\u00010\u0000*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"", "value", "Lx70/e0;", "a", "(Ljava/lang/String;)Lx70/e0;", "Lx70/h;", "element", "", "b", "(Lx70/h;Ljava/lang/String;)Ljava/lang/Void;", "", "k", "(Lx70/e0;)J", "Lu70/f;", "Lu70/f;", "j", "()Lu70/f;", "jsonUnquotedLiteralDescriptor", "i", "(Lx70/h;)Lx70/e0;", "jsonPrimitive", "", "h", "(Lx70/e0;)I", "int", "", "f", "(Lx70/e0;)D", "double", "", "g", "(Lx70/e0;)F", "float", "", "c", "(Lx70/e0;)Z", "boolean", "d", "(Lx70/e0;)Ljava/lang/Boolean;", "booleanOrNull", "e", "(Lx70/e0;)Ljava/lang/String;", "contentOrNull", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u70.f f86259a = r0.a("kotlinx.serialization.json.JsonUnquotedLiteral", t70.a.C(t0.f45130a));

    public static final e0 a(String str) {
        return str == null ? y.INSTANCE : new u(str, true, null, 4, null);
    }

    private static final Void b(h hVar, String str) {
        throw new IllegalArgumentException("Element " + o0.c(hVar.getClass()) + " is not a " + str);
    }

    public static final boolean c(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        Boolean boolD = y70.o0.d(e0Var.getContent());
        if (boolD != null) {
            return boolD.booleanValue();
        }
        throw new IllegalStateException(e0Var + " does not represent a Boolean");
    }

    public static final Boolean d(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        return y70.o0.d(e0Var.getContent());
    }

    public static final String e(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        if (e0Var instanceof y) {
            return null;
        }
        return e0Var.getContent();
    }

    public static final double f(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        return Double.parseDouble(e0Var.getContent());
    }

    public static final float g(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        return Float.parseFloat(e0Var.getContent());
    }

    public static final int h(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        try {
            long jK = k(e0Var);
            if (-2147483648L <= jK && jK <= 2147483647L) {
                return (int) jK;
            }
            throw new NumberFormatException(e0Var.getContent() + " is not an Int");
        } catch (JsonDecodingException e11) {
            throw new NumberFormatException(e11.getMessage());
        }
    }

    public static final e0 i(h hVar) {
        kotlin.jvm.internal.s.i(hVar, "<this>");
        e0 e0Var = hVar instanceof e0 ? (e0) hVar : null;
        if (e0Var != null) {
            return e0Var;
        }
        b(hVar, "JsonPrimitive");
        throw new KotlinNothingValueException();
    }

    public static final u70.f j() {
        return f86259a;
    }

    public static final long k(e0 e0Var) {
        kotlin.jvm.internal.s.i(e0Var, "<this>");
        return new l0(e0Var.getContent()).p();
    }
}
