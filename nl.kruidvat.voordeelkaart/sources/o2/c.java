package o2;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import o4.m;
import t2.e3;
import t2.x3;
import v4.r1;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f55435a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.v<o4.m, String, Boolean, ContextMenuColors, z30.q<? super r1, ? super InterfaceC3901q, ? super Integer, j0>, z30.a<j0>, InterfaceC3901q, Integer, j0> f55436b = h4.m.c(-1571120048, false, new z30.v() { // from class: o2.a
        @Override // z30.v
        public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
            return c.f((o4.m) obj, (String) obj2, ((Boolean) obj3).booleanValue(), (ContextMenuColors) obj4, (z30.q) obj5, (z30.a) obj6, (InterfaceC3901q) obj7, ((Integer) obj8).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<ContextMenuColors, InterfaceC3901q, Integer, j0> f55437c = h4.m.c(-1455401925, false, new z30.q() { // from class: o2.b
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((ContextMenuColors) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(ContextMenuColors contextMenuColors, InterfaceC3901q interfaceC3901q, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(contextMenuColors) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1455401925, i11, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1455401925.<anonymous> (ContextMenuUi.kt:305)");
            }
            m.Companion companion = o4.m.INSTANCE;
            s sVar = s.f55492a;
            t2.s.b(n2.j.d(x3.i(x3.h(e3.p(companion, 0.0f, sVar.e(), 1, null), 0.0f, 1, null), sVar.d()), contextMenuColors.getIconColor(), null, 2, null), interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(o4.m mVar, String str, boolean z11, ContextMenuColors contextMenuColors, z30.q qVar, z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901q.X(mVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901q.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901q.b(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901q.X(contextMenuColors) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901q.G(qVar) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i12 |= interfaceC3901q.G(aVar) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if (interfaceC3901q.q((599187 & i12) != 599186, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1571120048, i12, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUiKt.lambda$-1571120048.<anonymous> (ContextMenuUi.kt:136)");
            }
            d0.n(str, z11, contextMenuColors, mVar, qVar, aVar, interfaceC3901q, ((i12 >> 3) & 1022) | ((i12 << 9) & 7168) | (57344 & i12) | (i12 & 458752), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.q<ContextMenuColors, InterfaceC3901q, Integer, j0> c() {
        return f55437c;
    }

    public final z30.v<o4.m, String, Boolean, ContextMenuColors, z30.q<? super r1, ? super InterfaceC3901q, ? super Integer, j0>, z30.a<j0>, InterfaceC3901q, Integer, j0> d() {
        return f55436b;
    }
}
