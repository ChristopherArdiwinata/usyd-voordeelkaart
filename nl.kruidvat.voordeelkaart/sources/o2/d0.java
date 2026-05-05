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
import t2.i0;
import v4.r1;

/* JADX INFO: compiled from: ContextMenuUi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u001aC\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aK\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0007H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aW\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u001d\u0010\u001e\"\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"\u001a\u0010'\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/window/u;", "popupPositionProvider", "Lkotlin/Function0;", "Ll30/j0;", "onDismiss", "Lo4/m;", "modifier", "Lkotlin/Function1;", "Lo2/r;", "contextMenuBuilderBlock", "r", "(Landroidx/compose/ui/window/u;Lz30/a;Lo4/m;Lz30/l;Lz3/q;II)V", "Lo2/j;", "colors", "q", "(Landroidx/compose/ui/window/u;Lz30/a;Lo4/m;Lo2/j;Lz30/l;Lz3/q;II)V", "k", "(Lo4/m;Lo2/j;Lz30/l;Lz3/q;II)V", "Lt2/i0;", "content", "i", "(Lo2/j;Lo4/m;Lz30/q;Lz3/q;II)V", "", "label", "", "enabled", "Lv4/r1;", "leadingIcon", "onClick", "n", "(Ljava/lang/String;ZLo2/j;Lo4/m;Lz30/q;Lz30/a;Lz3/q;II)V", "Landroidx/compose/ui/window/v;", "a", "Landroidx/compose/ui/window/v;", "DefaultPopupProperties", "b", "Lo2/j;", "v", "()Lo2/j;", "DefaultContextMenuColors", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.v f55446a = new androidx.compose.ui.window.v(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ContextMenuColors f55447b;

    static {
        r1.Companion companion = r1.INSTANCE;
        f55447b = new ContextMenuColors(companion.i(), companion.a(), companion.a(), r1.n(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r1.n(companion.a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(o2.ContextMenuColors r28, o4.m r29, final z30.q<? super t2.i0, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.d0.i(o2.j, o4.m, z30.q, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(ContextMenuColors contextMenuColors, o4.m mVar, z30.q qVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        i(contextMenuColors, mVar, qVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final void k(o4.m mVar, ContextMenuColors contextMenuColors, final z30.l<? super r, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        final ContextMenuColors contextMenuColors2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-625529233);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i15 = i12 & 2;
        if (i15 != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(contextMenuColors) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(lVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            if (i14 != 0) {
                mVar = o4.m.INSTANCE;
            }
            o4.m mVar3 = mVar;
            if (i15 != 0) {
                contextMenuColors = f55447b;
            }
            final ContextMenuColors contextMenuColors3 = contextMenuColors;
            if (C3804c0.m()) {
                C3804c0.q(-625529233, i13, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder (ContextMenuUi.kt:132)");
            }
            i(contextMenuColors3, mVar3, h4.m.e(-250345048, true, new z30.q() { // from class: o2.y
                @Override // z30.q
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d0.l(lVar, contextMenuColors3, (i0) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, ((i13 >> 3) & 14) | 384 | ((i13 << 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            contextMenuColors2 = contextMenuColors3;
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
            contextMenuColors2 = contextMenuColors;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: o2.z
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d0.m(mVar2, contextMenuColors2, lVar, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(z30.l lVar, ContextMenuColors contextMenuColors, i0 i0Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-250345048, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumnBuilder.<anonymous> (ContextMenuUi.kt:134)");
            }
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new r(c.f55435a.d());
                interfaceC3901q.w(objE);
            }
            r rVar = (r) objE;
            rVar.e();
            lVar.invoke(rVar);
            rVar.c(contextMenuColors, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 m(o4.m mVar, ContextMenuColors contextMenuColors, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        k(mVar, contextMenuColors, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final java.lang.String r25, final boolean r26, final o2.ContextMenuColors r27, o4.m r28, z30.q<? super v4.r1, ? super kotlin.InterfaceC3901q, ? super java.lang.Integer, l30.j0> r29, final z30.a<l30.j0> r30, kotlin.InterfaceC3901q r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.d0.n(java.lang.String, boolean, o2.j, o4.m, z30.q, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 o(boolean z11, z30.a aVar) {
        if (z11) {
            aVar.invoke();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p(String str, boolean z11, ContextMenuColors contextMenuColors, o4.m mVar, z30.q qVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        n(str, z11, contextMenuColors, mVar, qVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void q(final androidx.compose.ui.window.u r14, final z30.a<l30.j0> r15, o4.m r16, final o2.ContextMenuColors r17, final z30.l<? super o2.r, l30.j0> r18, kotlin.InterfaceC3901q r19, final int r20, final int r21) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.d0.q(androidx.compose.ui.window.u, z30.a, o4.m, o2.j, z30.l, z3.q, int, int):void");
    }

    public static final void r(androidx.compose.ui.window.u uVar, z30.a<j0> aVar, o4.m mVar, z30.l<? super r, j0> lVar, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        z30.a<j0> aVar2;
        final z30.l<? super r, j0> lVar2;
        final androidx.compose.ui.window.u uVar2;
        final o4.m mVar2;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(307841774);
        if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(uVar) ? 4 : 2) | i11;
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
            o4.m mVar3 = mVar;
            if (C3804c0.m()) {
                C3804c0.q(307841774, i13, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.kt:99)");
            }
            aVar2 = aVar;
            q(uVar, aVar2, mVar3, e0.b(interfaceC3901qJ, 0), lVar, interfaceC3901qJ, (i13 & 1022) | ((i13 << 3) & 57344), 0);
            uVar2 = uVar;
            lVar2 = lVar;
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            aVar2 = aVar;
            lVar2 = lVar;
            uVar2 = uVar;
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            final z30.a<j0> aVar3 = aVar2;
            interfaceC3878m4M.a(new z30.p() { // from class: o2.v
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return d0.s(uVar2, aVar3, mVar2, lVar2, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(androidx.compose.ui.window.u uVar, z30.a aVar, o4.m mVar, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        r(uVar, aVar, mVar, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 t(o4.m mVar, ContextMenuColors contextMenuColors, z30.l lVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1271367778, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.kt:123)");
            }
            k(mVar, contextMenuColors, lVar, interfaceC3901q, 0, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 u(androidx.compose.ui.window.u uVar, z30.a aVar, o4.m mVar, ContextMenuColors contextMenuColors, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        q(uVar, aVar, mVar, contextMenuColors, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }

    public static final ContextMenuColors v() {
        return f55447b;
    }
}
