package o2;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import o2.ContextMenuState;

/* JADX INFO: compiled from: ContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001ak\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aC\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lo2/t;", "state", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "Lkotlin/Function1;", "Lo2/r;", "contextMenuBuilderBlock", "Lo4/m;", "modifier", "", "enabled", "onOpenGesture", "content", "i", "(Lo2/t;Lz30/a;Lz30/l;Lo4/m;ZLz30/a;Lz30/p;Lz3/q;II)V", "f", "(Lo2/t;Lz30/a;Lo4/m;Lz30/l;Lz3/q;II)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {
    public static final void f(final ContextMenuState contextMenuState, final z30.a<j0> aVar, o4.m mVar, final z30.l<? super r, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        InterfaceC3901q interfaceC3901q2;
        final o4.m mVar2;
        InterfaceC3878m4 interfaceC3878m4M;
        z30.p<? super InterfaceC3901q, ? super Integer, j0> pVar;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-195055274);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(contextMenuState) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(aVar) ? 32 : 16;
        }
        int i14 = i12 & 4;
        if (i14 != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.X(mVar) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i13 & 1171) != 1170, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            mVar2 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(-195055274, i13, -1, "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.kt:73)");
            }
            ContextMenuState.a aVarA = contextMenuState.a();
            if (!(aVarA instanceof ContextMenuState.a.Open)) {
                if (C3804c0.m()) {
                    C3804c0.p();
                }
                interfaceC3878m4M = interfaceC3901qJ.m();
                if (interfaceC3878m4M != null) {
                    pVar = new z30.p() { // from class: o2.g
                        @Override // z30.p
                        public final Object invoke(Object obj, Object obj2) {
                            return i.g(contextMenuState, aVar, mVar2, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                        }
                    };
                    interfaceC3878m4M.a(pVar);
                }
                return;
            }
            ContextMenuState.a.Open open = (ContextMenuState.a.Open) aVarA;
            boolean zX = interfaceC3901qJ.X(open);
            Object objE = interfaceC3901qJ.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                n nVar = new n(l6.p.d(open.getOffset()), (z30.p) null, 2, (DefaultConstructorMarker) null);
                interfaceC3901qJ.w(nVar);
                objE = nVar;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            d0.r((n) objE, aVar, mVar2, lVar, interfaceC3901q2, i13 & 8176, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
            mVar2 = mVar;
        }
        interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            pVar = new z30.p() { // from class: o2.h
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return i.h(contextMenuState, aVar, mVar2, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            };
            interfaceC3878m4M.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(ContextMenuState contextMenuState, z30.a aVar, o4.m mVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(contextMenuState, aVar, mVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(ContextMenuState contextMenuState, z30.a aVar, o4.m mVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(contextMenuState, aVar, mVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final o2.ContextMenuState r17, final z30.a<l30.j0> r18, final z30.l<? super o2.r, l30.j0> r19, o4.m r20, boolean r21, z30.a<l30.j0> r22, final z30.p<? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r23, kotlin.InterfaceC3901q r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.i.i(o2.t, z30.a, z30.l, o4.m, boolean, z30.a, z30.p, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(z30.a aVar, ContextMenuState contextMenuState, u4.e eVar) {
        aVar.invoke();
        contextMenuState.b(new ContextMenuState.a.Open(eVar.getPackedValue(), null));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(ContextMenuState contextMenuState, z30.a aVar, z30.l lVar, o4.m mVar, boolean z11, z30.a aVar2, z30.p pVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(contextMenuState, aVar, lVar, mVar, z11, aVar2, pVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
