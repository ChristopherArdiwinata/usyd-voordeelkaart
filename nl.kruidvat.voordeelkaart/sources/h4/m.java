package h4;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.C3898p3;
import kotlin.InterfaceC3884n3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ComposableLambda.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, d2 = {"", "bits", "slot", "a", "(II)I", "g", "(I)I", "d", "Lz3/n3;", "other", "", "f", "(Lz3/n3;Lz3/n3;)Z", "Lz3/q;", "composer", "key", "tracked", "", "block", "Lh4/f;", "b", "(Lz3/q;IZLjava/lang/Object;)Lh4/f;", "c", "(IZLjava/lang/Object;)Lh4/f;", "e", "(IZLjava/lang/Object;Lz3/q;I)Lh4/f;", "Ljava/lang/Object;", "lambdaKey", "runtime"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f34297a = new Object();

    public static final int a(int i11, int i12) {
        return i11 << (((i12 % 10) * 3) + 1);
    }

    public static final f b(InterfaceC3901q interfaceC3901q, int i11, boolean z11, Object obj) {
        l lVar;
        interfaceC3901q.I(Integer.rotateLeft(i11, 1), f34297a);
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            lVar = new l(i11, z11, obj);
            interfaceC3901q.w(lVar);
        } else {
            kotlin.jvm.internal.s.g(objE, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            lVar = (l) objE;
            lVar.A(obj);
        }
        interfaceC3901q.V();
        return lVar;
    }

    public static final f c(int i11, boolean z11, Object obj) {
        return new l(i11, z11, obj);
    }

    public static final int d(int i11) {
        return a(2, i11);
    }

    public static final f e(int i11, boolean z11, Object obj, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(-1573003438, i12, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1372)");
        }
        Object objE = interfaceC3901q.E();
        if (objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new l(i11, z11, obj);
            interfaceC3901q.w(objE);
        }
        l lVar = (l) objE;
        lVar.A(obj);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return lVar;
    }

    public static final boolean f(InterfaceC3884n3 interfaceC3884n3, InterfaceC3884n3 interfaceC3884n32) {
        if (interfaceC3884n3 == null) {
            return true;
        }
        if (!(interfaceC3884n3 instanceof C3898p3) || !(interfaceC3884n32 instanceof C3898p3)) {
            return false;
        }
        C3898p3 c3898p3 = (C3898p3) interfaceC3884n3;
        return !c3898p3.u() || kotlin.jvm.internal.s.e(interfaceC3884n3, interfaceC3884n32) || kotlin.jvm.internal.s.e(c3898p3.getAnchor(), ((C3898p3) interfaceC3884n32).getAnchor());
    }

    public static final int g(int i11) {
        return a(1, i11);
    }
}
