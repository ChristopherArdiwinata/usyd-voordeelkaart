package i70;

import com.adyen.threeds2.R;
import f70.b2;
import kotlin.C2351g;
import kotlin.InterfaceC2359o;
import kotlin.Metadata;

/* JADX INFO: compiled from: Context.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"T", "Li70/g;", "", "capacity", "Lh70/a;", "onBufferOverflow", "a", "(Li70/g;ILh70/a;)Li70/g;", "d", "(Li70/g;)Li70/g;", "Lp30/h;", "context", "e", "(Li70/g;Lp30/h;)Li70/g;", "Ll30/j0;", "c", "(Lp30/h;)V", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class m {
    public static final <T> g<T> a(g<? extends T> gVar, int i11, h70.a aVar) {
        if (i11 < 0 && i11 != -2 && i11 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i11).toString());
        }
        if (i11 == -1 && aVar != h70.a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i11 == -1) {
            aVar = h70.a.DROP_OLDEST;
            i11 = 0;
        }
        int i12 = i11;
        h70.a aVar2 = aVar;
        if (gVar instanceof InterfaceC2359o) {
            return InterfaceC2359o.a.a((InterfaceC2359o) gVar, null, i12, aVar2, 1, null);
        }
        return new C2351g(gVar, null, i12, aVar2, 2, null);
    }

    public static /* synthetic */ g b(g gVar, int i11, h70.a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = -2;
        }
        if ((i12 & 2) != 0) {
            aVar = h70.a.SUSPEND;
        }
        return i.c(gVar, i11, aVar);
    }

    private static final void c(p30.h hVar) {
        if (hVar.get(b2.INSTANCE) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + hVar).toString());
    }

    public static final <T> g<T> d(g<? extends T> gVar) {
        return b(gVar, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> g<T> e(g<? extends T> gVar, p30.h hVar) {
        c(hVar);
        if (kotlin.jvm.internal.s.e(hVar, p30.i.f60821a)) {
            return gVar;
        }
        if (gVar instanceof InterfaceC2359o) {
            return InterfaceC2359o.a.a((InterfaceC2359o) gVar, hVar, 0, null, 6, null);
        }
        return new C2351g(gVar, hVar, 0, null, 12, null);
    }
}
