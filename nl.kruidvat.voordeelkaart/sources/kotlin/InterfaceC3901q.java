package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import l30.j0;
import m20.a;
import n4.g;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: z3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 v2\u00020\u0001:\u0001vJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H'¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u0004H'¢\u0006\u0004\b\u001c\u0010\bJ#\u0010 \u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH'¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H'¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u00020\u0004H'¢\u0006\u0004\b#\u0010\bJ!\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u0004H'¢\u0006\u0004\b%\u0010\bJ\u0017\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0002H'¢\u0006\u0004\b'\u0010\u0006J=\u0010+\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u001d2\u0006\u0010(\u001a\u00028\u00002\u0018\u0010*\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040)H'¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0017H\u0017¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0002H\u0017¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00172\u0006\u0010(\u001a\u000207H\u0017¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00172\u0006\u0010(\u001a\u00020:H\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00172\u0006\u0010(\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\b@\u00102J\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH'¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u0002H'¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00042\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u001eH'¢\u0006\u0004\bJ\u0010!J#\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000KH'¢\u0006\u0004\bL\u0010MJ#\u0010Q\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030O0NH'¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0004H'¢\u0006\u0004\bS\u0010\bJ\u001b\u0010T\u001a\u00020\u00042\n\u0010(\u001a\u0006\u0012\u0002\b\u00030OH'¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0004H'¢\u0006\u0004\bV\u0010\bJ\u000f\u0010W\u001a\u00020\u0004H&¢\u0006\u0004\bW\u0010\bJ\u000f\u0010Y\u001a\u00020XH'¢\u0006\u0004\bY\u0010ZR\u001e\u0010_\u001a\u0006\u0012\u0002\b\u00030[8&X§\u0004¢\u0006\f\u0012\u0004\b^\u0010\b\u001a\u0004\b\\\u0010]R\u001a\u0010c\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bb\u0010\b\u001a\u0004\b`\u0010aR\u001a\u0010f\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\be\u0010\b\u001a\u0004\bd\u0010aR\u001a\u0010i\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bh\u0010\b\u001a\u0004\bg\u0010aR\u001c\u0010m\u001a\u0004\u0018\u00010A8&X§\u0004¢\u0006\f\u0012\u0004\bl\u0010\b\u001a\u0004\bj\u0010kR\u001a\u0010p\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\bo\u0010\b\u001a\u0004\b\u001d\u0010nR\u001e\u0010u\u001a\u00060:j\u0002`q8&X§\u0004¢\u0006\f\u0012\u0004\bt\u0010\b\u001a\u0004\br\u0010sR\u001a\u0010x\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\bw\u0010\b\u001a\u0004\bv\u0010nR\u0014\u0010|\u001a\u00020y8&X¦\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8&X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u001f\u0010\u0085\u0001\u001a\u00030\u0081\u00018'X§\u0004¢\u0006\u000f\u0012\u0005\b\u0084\u0001\u0010\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\u0082\u0001\u0002\u0086\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0087\u0001À\u0006\u0001"}, d2 = {"Lz3/q;", "", "", "key", "Ll30/j0;", a.f49006c, "(I)V", "W", "()V", "Y", "R", "dataKey", "I", "(ILjava/lang/Object;)V", "V", i.f21753n, "z", "j", "(I)Lz3/q;", "Lz3/m4;", "m", "()Lz3/m4;", "N", "", "changed", "i", "(Z)V", "n", "J", "T", "Lkotlin/Function0;", "factory", "M", "(Lz30/a;)V", "u", "y", "K", "C", "marker", "r", "value", "Lkotlin/Function2;", "block", "f", "(Ljava/lang/Object;Lz30/p;)V", "E", "()Ljava/lang/Object;", "w", "(Ljava/lang/Object;)V", "X", "(Ljava/lang/Object;)Z", "b", "(Z)Z", "d", "(I)Z", "", "c", "(F)Z", "", "e", "(J)Z", "", "g", "(D)Z", "G", "Lz3/n3;", "scope", "v", "(Lz3/n3;)V", "parametersChanged", "flags", "q", "(ZI)Z", "effect", a.f49005b, "Lz3/j0;", "Q", "(Lz3/j0;)Ljava/lang/Object;", "", "Lz3/m3;", "values", "o", "([Lz3/m3;)V", "O", i.f21760u, "(Lz3/m3;)V", "x", "A", "Lz3/e0;", "U", "()Lz3/e0;", "Lz3/d;", "l", "()Lz3/d;", "getApplier$annotations", "applier", "h", "()Z", "getInserting$annotations", "inserting", "k", "getSkipping$annotations", "skipping", i.f21752m, "getDefaultsInvalid$annotations", "defaultsInvalid", "B", "()Lz3/n3;", "getRecomposeScope$annotations", "recomposeScope", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "Landroidx/compose/runtime/CompositeKeyHashCode;", "p", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "a", "getCurrentMarker$annotations", "currentMarker", "Lz3/o0;", "t", "()Lz3/o0;", "currentCompositionLocalMap", "Ln4/g;", "F", "()Ln4/g;", "compositionData", "Lp30/h;", "s", "()Lp30/h;", "getApplyCoroutineContext$annotations", "applyCoroutineContext", "Lz3/x;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3901q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f91685a;

    /* JADX INFO: renamed from: z3.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Composer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lz3/q$a;", "", "<init>", "()V", "b", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Empty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f91685a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final Object Empty = new C1340a();

        /* JADX INFO: renamed from: z3.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Composer.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"z3/q$a$a", "", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1340a {
            C1340a() {
            }

            public String toString() {
                return "Empty";
            }
        }

        private Companion() {
        }

        public final Object a() {
            return Empty;
        }
    }

    void A();

    InterfaceC3884n3 B();

    void C();

    void D(int key);

    Object E();

    g F();

    default boolean G(Object value) {
        return X(value);
    }

    void H();

    void I(int key, Object dataKey);

    void J();

    void K(int key, Object dataKey);

    void L(C3877m3<?> value);

    <T> void M(z30.a<? extends T> factory);

    void N();

    void O();

    boolean P();

    <T> T Q(AbstractC3853j0<T> key);

    void R();

    void S(z30.a<j0> effect);

    default int T() {
        return Long.hashCode(p());
    }

    AbstractC3818e0 U();

    void V();

    void W();

    boolean X(Object value);

    void Y(int key);

    int a();

    default boolean b(boolean value) {
        return b(value);
    }

    default boolean c(float value) {
        return c(value);
    }

    default boolean d(int value) {
        return d(value);
    }

    default boolean e(long value) {
        return e(value);
    }

    <V, T> void f(V value, p<? super T, ? super V, j0> block);

    default boolean g(double value) {
        return g(value);
    }

    boolean h();

    void i(boolean changed);

    InterfaceC3901q j(int key);

    boolean k();

    InterfaceC3810d<?> l();

    InterfaceC3878m4 m();

    void n();

    void o(C3877m3<?>[] values);

    long p();

    boolean q(boolean parametersChanged, int flags);

    void r(int marker);

    h s();

    InterfaceC3888o0 t();

    void u();

    void v(InterfaceC3884n3 scope);

    void w(Object value);

    void x();

    void y();

    void z();
}
