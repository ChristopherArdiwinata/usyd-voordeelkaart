package nl.kruidvat.customer.app.ui.gandalf.composable;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.aswgandalf.model.GandalfCMSParagraphComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C1421b;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ParagraphComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lo4/m;", "modifier", "Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;", "component", "Lkotlin/Function1;", "", "Ll30/j0;", "onOpenUrl", "d", "(Lo4/m;Lcom/ovolab/aswgandalf/model/GandalfCMSParagraphComponent;Lz30/l;Lz3/q;II)V", "text", "Lv4/r1;", OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BACKGROUND_COLOR, "f", "(Lo4/m;Ljava/lang/String;JJLz30/l;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l3 {
    public static final void d(o4.m mVar, final GandalfCMSParagraphComponent component, final z30.l<? super String, l30.j0> onOpenUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        int i13;
        final o4.m mVar2;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(onOpenUrl, "onOpenUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-1168044704);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (interfaceC3901qJ.X(mVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.G(component) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenUrl) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i13 & 147) != 146, i13 & 1)) {
            o4.m mVar3 = i14 != 0 ? o4.m.INSTANCE : mVar;
            if (C3804c0.m()) {
                C3804c0.q(-1168044704, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ParagraphComposable (ParagraphComposable.kt:18)");
            }
            String content = component.getContent();
            if (content == null) {
                content = component.getPlainText();
            }
            String str = content;
            String headerColor = component.getHeaderColor();
            long jA = headerColor != null ? C1421b.a(headerColor) : ce0.a.u0();
            String backgroundColor = component.getBackgroundColor();
            f(mVar3, str, jA, backgroundColor != null ? C1421b.a(backgroundColor) : ce0.a.c(), onOpenUrl, interfaceC3901qJ, (i13 & 14) | (57344 & (i13 << 6)), 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar2 = mVar3;
        } else {
            interfaceC3901qJ.N();
            mVar2 = mVar;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.i3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l3.e(mVar2, component, onOpenUrl, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(o4.m mVar, GandalfCMSParagraphComponent gandalfCMSParagraphComponent, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        d(mVar, gandalfCMSParagraphComponent, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void f(o4.m mVar, final String str, final long j11, final long j12, final z30.l<? super String, l30.j0> onOpenUrl, InterfaceC3901q interfaceC3901q, final int i11, final int i12) {
        o4.m mVar2;
        int i13;
        long j13;
        final o4.m mVar3;
        kotlin.jvm.internal.s.i(onOpenUrl, "onOpenUrl");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(392640338);
        int i14 = i12 & 1;
        if (i14 != 0) {
            i13 = i11 | 6;
            mVar2 = mVar;
        } else if ((i11 & 6) == 0) {
            mVar2 = mVar;
            i13 = (interfaceC3901qJ.X(mVar2) ? 4 : 2) | i11;
        } else {
            mVar2 = mVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= interfaceC3901qJ.X(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= interfaceC3901qJ.e(j11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            j13 = j12;
            i13 |= interfaceC3901qJ.e(j13) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        } else {
            j13 = j12;
        }
        if ((i11 & 24576) == 0) {
            i13 |= interfaceC3901qJ.G(onOpenUrl) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i13 & 9363) != 9362, i13 & 1)) {
            o4.m mVar4 = i14 != 0 ? o4.m.INSTANCE : mVar2;
            if (C3804c0.m()) {
                C3804c0.q(392640338, i13, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ParagraphComposable (ParagraphComposable.kt:35)");
            }
            if (str == null) {
                interfaceC3901qJ.Y(1952542647);
            } else {
                interfaceC3901qJ.Y(-629751414);
                o4.m mVarD = n2.j.d(mVar4, j13, null, 2, null);
                long jR = ce0.a.R();
                boolean z11 = (57344 & i13) == 16384;
                Object objE = interfaceC3901qJ.E();
                if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
                    objE = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.j3
                        @Override // z30.l
                        public final Object invoke(Object obj) {
                            return l3.g(onOpenUrl, (String) obj);
                        }
                    };
                    interfaceC3901qJ.w(objE);
                }
                ee0.y0.c(str, mVarD, j11, jR, 0L, (z30.l) objE, interfaceC3901qJ, ((i13 >> 3) & 14) | 3072 | (i13 & 896), 8);
            }
            interfaceC3901qJ.R();
            if (C3804c0.m()) {
                C3804c0.p();
            }
            mVar3 = mVar4;
        } else {
            interfaceC3901qJ.N();
            mVar3 = mVar2;
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.k3
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l3.h(mVar3, str, j11, j12, onOpenUrl, i11, i12, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 g(z30.l lVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        lVar.invoke(it);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 h(o4.m mVar, String str, long j11, long j12, z30.l lVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        f(mVar, str, j11, j12, lVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }
}
