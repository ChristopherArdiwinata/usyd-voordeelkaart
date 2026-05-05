package h00;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.x;
import t2.x3;
import z30.s;

/* JADX INFO: compiled from: GandalfKVHomeWrapper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f33386a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<x, InterfaceC3901q, Integer, j0> f33387b = h4.m.c(-179452646, false, new z30.q() { // from class: h00.c
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return f.g((x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static s<Boolean, z30.a<j0>, z30.p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> f33388c = h4.m.c(574871379, false, new s() { // from class: h00.d
        @Override // z30.s
        public final Object y(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return f.e(((Boolean) obj).booleanValue(), (z30.a) obj2, (z30.p) obj3, (InterfaceC3901q) obj4, ((Integer) obj5).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(boolean z11, z30.a refresh, final z30.p innerContent, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        kotlin.jvm.internal.s.i(refresh, "refresh");
        kotlin.jvm.internal.s.i(innerContent, "innerContent");
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.b(z11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.G(refresh) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.G(innerContent) ? 256 : 128;
        }
        if (interfaceC3901q.q((i12 & 1171) != 1170, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(574871379, i12, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.ComposableSingletons$GandalfKVHomeWrapperKt.lambda$574871379.<anonymous> (GandalfKVHomeWrapper.kt:44)");
            }
            x3.q.n(z11, refresh, x3.f(o4.m.INSTANCE, 0.0f, 1, null), null, null, f33387b, h4.m.e(-2051314375, true, new z30.q() { // from class: h00.e
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f.f(innerContent, (x) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901q, 54), interfaceC3901q, (i12 & 14) | 1769856 | (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 24);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(z30.p pVar, x PullToRefreshBox, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(PullToRefreshBox, "$this$PullToRefreshBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2051314375, i11, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.ComposableSingletons$GandalfKVHomeWrapperKt.lambda$574871379.<anonymous>.<anonymous> (GandalfKVHomeWrapper.kt:50)");
            }
            pVar.invoke(interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(x PullToRefreshBox, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(PullToRefreshBox, "$this$PullToRefreshBox");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-179452646, i11, -1, "com.ovolab.aswgandalf.ui.kv.multiplehomepages.ComposableSingletons$GandalfKVHomeWrapperKt.lambda$-179452646.<anonymous> (GandalfKVHomeWrapper.kt:48)");
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final s<Boolean, z30.a<j0>, z30.p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> d() {
        return f33388c;
    }
}
