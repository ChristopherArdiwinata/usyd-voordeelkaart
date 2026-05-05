package kotlin;

import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import com.google.protobuf.s1;
import cx.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import pv.w;

/* JADX INFO: renamed from: sv.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EvaluateResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n\u0082\u0001\u0003\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lsv/n;", "", "<init>", "()V", "Lcx/x;", "f", "()Lcx/x;", "value", "", "g", "()Z", "isError", "h", "isSuccess", "i", "isUnset", "a", "Lsv/o;", "Lsv/p;", "Lsv/q;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2949n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final EvaluateResultValue f69926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final EvaluateResultValue f69927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final EvaluateResultValue f69928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final EvaluateResultValue f69929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final EvaluateResultValue f69930f;

    /* JADX INFO: renamed from: sv.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EvaluateResult.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001e\u001a\u00020\u00062\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0013¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+R\u0017\u0010,\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u00100\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010/R\u0017\u00102\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/R\u0017\u00104\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u0010/R\u0017\u00106\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010-\u001a\u0004\b7\u0010/¨\u00068"}, d2 = {"Lsv/n$a;", "", "<init>", "()V", "", "boolean", "Lsv/q;", "a", "(Ljava/lang/Boolean;)Lsv/q;", "b", "(Z)Lsv/q;", "", "double", "c", "(D)Lsv/q;", "", Constants.LONG, "k", "(J)Lsv/q;", "", "int", "j", "(I)Lsv/q;", "", "string", "l", "(Ljava/lang/String;)Lsv/q;", "", "Lcx/x;", "list", "i", "(Ljava/util/List;)Lsv/q;", "Lcom/google/protobuf/s1;", "timestamp", "Lsv/n;", "n", "(Lcom/google/protobuf/s1;)Lsv/n;", "seconds", "nanos", "m", "(JI)Lsv/n;", "value", "o", "(Lcx/x;)Lsv/q;", "TRUE", "Lsv/q;", "h", "()Lsv/q;", "FALSE", "e", "NULL", "g", "DOUBLE_ZERO", "d", "LONG_ZERO", "f", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EvaluateResultValue a(Boolean bool) {
            return bool == null ? g() : b(bool.booleanValue());
        }

        public final EvaluateResultValue b(boolean z11) {
            return z11 ? h() : e();
        }

        public final EvaluateResultValue c(double d11) {
            return new EvaluateResultValue(w.u(d11));
        }

        public final EvaluateResultValue d() {
            return AbstractC2949n.f69929e;
        }

        public final EvaluateResultValue e() {
            return AbstractC2949n.f69927c;
        }

        public final EvaluateResultValue f() {
            return AbstractC2949n.f69930f;
        }

        public final EvaluateResultValue g() {
            return AbstractC2949n.f69928d;
        }

        public final EvaluateResultValue h() {
            return AbstractC2949n.f69926b;
        }

        public final EvaluateResultValue i(List<x> list) {
            s.i(list, "list");
            return new EvaluateResultValue(w.E(list));
        }

        public final EvaluateResultValue j(int i11) {
            return new EvaluateResultValue(w.x(i11));
        }

        public final EvaluateResultValue k(long j11) {
            return new EvaluateResultValue(w.x(j11));
        }

        public final EvaluateResultValue l(String string) {
            s.i(string, "string");
            return new EvaluateResultValue(w.G(string));
        }

        public final AbstractC2949n m(long seconds, int nanos) {
            try {
                return n(w.b0(seconds, nanos));
            } catch (IllegalArgumentException unused) {
                return C2951o.f69932g;
            }
        }

        public final AbstractC2949n n(s1 timestamp) {
            s.i(timestamp, "timestamp");
            return new EvaluateResultValue(w.D(timestamp));
        }

        public final EvaluateResultValue o(x value) {
            s.i(value, "value");
            return new EvaluateResultValue(value);
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        f69926b = new EvaluateResultValue(w.TRUE_VALUE);
        f69927c = new EvaluateResultValue(w.FALSE_VALUE);
        f69928d = new EvaluateResultValue(w.NULL_VALUE);
        f69929e = companion.c(0.0d);
        f69930f = companion.j(0);
    }

    public /* synthetic */ AbstractC2949n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: f */
    public abstract x getValue();

    /* JADX INFO: renamed from: g */
    public abstract boolean getIsError();

    /* JADX INFO: renamed from: h */
    public abstract boolean getIsSuccess();

    /* JADX INFO: renamed from: i */
    public abstract boolean getIsUnset();

    private AbstractC2949n() {
    }
}
