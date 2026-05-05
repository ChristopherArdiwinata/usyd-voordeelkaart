package hc;

import com.adyen.threeds2.R;
import java.io.IOException;
import jf0.f0;
import jf0.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: NetworkClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0083@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006 "}, d2 = {"Lhc/r;", "Lhc/q;", "Ljf0/g;", "source", "g", "(Ljf0/g;)Ljf0/g;", "Ljf0/f;", "sink", "Ll30/j0;", "A", "(Ljf0/g;Ljf0/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljf0/k;", "fileSystem", "Ljf0/f0;", "path", "E", "(Ljf0/g;Ljf0/k;Ljf0/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Ljf0/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljf0/g;", "coil-network-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jf0.g source;

    private /* synthetic */ r(jf0.g gVar) {
        this.source = gVar;
    }

    public static Object A(jf0.g gVar, jf0.f fVar, Continuation<? super j0> continuation) throws IOException {
        gVar.w1(fVar);
        return j0.f45804a;
    }

    public static Object E(jf0.g gVar, jf0.k kVar, f0 f0Var, Continuation<? super j0> continuation) throws Throwable {
        jf0.f fVarB = z.b(kVar.o0(f0Var, false));
        try {
            kotlin.coroutines.jvm.internal.b.e(gVar.w1(fVarB));
            if (fVarB != null) {
                try {
                    fVarB.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                th = null;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fVarB != null) {
                try {
                    fVarB.close();
                } catch (Throwable th4) {
                    l30.g.a(th, th4);
                }
            }
        }
        if (th == null) {
            return j0.f45804a;
        }
        throw th;
    }

    public static final /* synthetic */ r e(jf0.g gVar) {
        return new r(gVar);
    }

    public static void f(jf0.g gVar) throws IOException {
        gVar.close();
    }

    public static boolean k(jf0.g gVar, Object obj) {
        return (obj instanceof r) && s.e(gVar, ((r) obj).getSource());
    }

    public static int s(jf0.g gVar) {
        return gVar.hashCode();
    }

    public static String u(jf0.g gVar) {
        return "SourceResponseBody(source=" + gVar + ')';
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        f(this.source);
    }

    public boolean equals(Object other) {
        return k(this.source, other);
    }

    @Override // hc.q
    public Object h1(jf0.k kVar, f0 f0Var, Continuation<? super j0> continuation) {
        return E(this.source, kVar, f0Var, continuation);
    }

    public int hashCode() {
        return s(this.source);
    }

    @Override // hc.q
    public Object p(jf0.f fVar, Continuation<? super j0> continuation) {
        return A(this.source, fVar, continuation);
    }

    public String toString() {
        return u(this.source);
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final /* synthetic */ jf0.g getSource() {
        return this.source;
    }

    public static jf0.g g(jf0.g gVar) {
        return gVar;
    }
}
