package bc0;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f40.k;
import kotlin.AbstractC3745h1;
import kotlin.C3126q1;
import kotlin.C3154t2;
import kotlin.C3735e0;
import kotlin.C3757l1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3777u0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.i;
import n5.g;
import o4.m;
import t2.e3;
import t2.f0;
import t2.j;
import t2.l;
import t2.x3;
import v4.t1;
import z30.p;
import z30.q;
import z30.r;

/* JADX INFO: compiled from: DigitalSavingsBodyScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0007\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"", "enabledImageUrl", "disabledImageUrl", "", "digitalSavingsFullCard", "userPoints", "Ll30/j0;", "h", "(Ljava/lang/String;Ljava/lang/String;IILz3/q;I)V", "index", "Lo4/m;", "modifier", "imageUrl", "f", "(ILo4/m;Ljava/lang/String;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final int r31, o4.m r32, java.lang.String r33, kotlin.InterfaceC3901q r34, final int r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bc0.f.f(int, o4.m, java.lang.String, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(int i11, m mVar, String str, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        f(i11, mVar, str, interfaceC3901q, C3905q3.a(i12 | 1), i13);
        return j0.f45804a;
    }

    public static final void h(final String str, final String str2, final int i11, final int i12, InterfaceC3901q interfaceC3901q, final int i13) {
        int i14;
        final String str3;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(2081452508);
        if ((i13 & 6) == 0) {
            i14 = (interfaceC3901qJ.X(str) ? 4 : 2) | i13;
        } else {
            i14 = i13;
        }
        if ((i13 & 48) == 0) {
            str3 = str2;
            i14 |= interfaceC3901qJ.X(str3) ? 32 : 16;
        } else {
            str3 = str2;
        }
        if ((i13 & 384) == 0) {
            i14 |= interfaceC3901qJ.d(i11) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i14 |= interfaceC3901qJ.d(i12) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if (interfaceC3901qJ.q((i14 & 1171) != 1170, i14 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(2081452508, i14, -1, "nl.kruidvat.customer.app.ui.digital_saving.body.DigitalSavingsBodyScreen (DigitalSavingsBodyScreen.kt:33)");
            }
            final int iF = k.f((int) Math.ceil(i12 / i11), 1);
            boolean zD = interfaceC3901qJ.d(iF);
            Object objE = interfaceC3901qJ.E();
            if (zD || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new z30.a() { // from class: bc0.b
                    @Override // z30.a
                    public final Object invoke() {
                        return Integer.valueOf(f.i(iF));
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            final AbstractC3745h1 abstractC3745h1N = C3757l1.n(iF, 0.0f, (z30.a) objE, interfaceC3901qJ, 0, 2);
            m.Companion companion = m.INSTANCE;
            float f11 = 16;
            m mVarN = e3.n(x3.h(companion, 0.0f, 1, null), i.j(f11));
            InterfaceC2455v0 interfaceC2455v0A = f0.a(j.f70622a.k(), o4.e.INSTANCE.g(), interfaceC3901qJ, 48);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901qJ, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901qJ.t();
            m mVarE = o4.k.e(interfaceC3901qJ, mVarN);
            g.Companion companion2 = n5.g.INSTANCE;
            z30.a<n5.g> aVarB = companion2.b();
            if (interfaceC3901qJ.l() == null) {
                C3873m.d();
            }
            interfaceC3901qJ.J();
            if (interfaceC3901qJ.getInserting()) {
                interfaceC3901qJ.M(aVarB);
            } else {
                interfaceC3901qJ.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901qJ);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0A, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion2.c());
            C3970z5.g(interfaceC3901qC, companion2.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            t2.j0 j0Var = t2.j0.f70646a;
            C3735e0.g(abstractC3745h1N, null, null, null, 0, i.j(8), null, null, false, false, null, null, null, null, h4.m.e(-294928635, true, new r() { // from class: bc0.c
                @Override // z30.r
                public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
                    return f.j(i11, abstractC3745h1N, i12, str, str3, (InterfaceC3777u0) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
                }
            }, interfaceC3901qJ, 54), interfaceC3901qJ, 196608, 24576, 16350);
            interfaceC3901qJ = interfaceC3901qJ;
            if (iF > 1) {
                interfaceC3901qJ.Y(1600996067);
                C3154t2.j(abstractC3745h1N, e3.r(companion, 0.0f, i.j(f11), 0.0f, 0.0f, 13, null), 0L, t1.d(4292730333L), interfaceC3901qJ, 3120, 4);
                interfaceC3901qJ = interfaceC3901qJ;
            } else {
                interfaceC3901qJ.Y(1598299036);
            }
            interfaceC3901qJ.R();
            interfaceC3901qJ.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: bc0.d
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return f.l(str, str2, i11, i12, i13, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 j(final int i11, final AbstractC3745h1 abstractC3745h1, final int i12, final String str, final String str2, InterfaceC3777u0 HorizontalPager, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        s.i(HorizontalPager, "$this$HorizontalPager");
        if (C3804c0.m()) {
            C3804c0.q(-294928635, i14, -1, "nl.kruidvat.customer.app.ui.digital_saving.body.DigitalSavingsBodyScreen.<anonymous>.<anonymous> (DigitalSavingsBodyScreen.kt:48)");
        }
        h.b(5, i11, null, h4.m.e(-1456548813, true, new q() { // from class: bc0.e
            @Override // z30.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return f.k(abstractC3745h1, i11, i12, str, str2, ((Integer) obj).intValue(), (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
            }
        }, interfaceC3901q, 54), interfaceC3901q, 3078, 4);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 k(AbstractC3745h1 abstractC3745h1, int i11, int i12, String str, String str2, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        int i15;
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3901q.d(i13) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if (interfaceC3901q.q((i15 & 19) != 18, i15 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1456548813, i15, -1, "nl.kruidvat.customer.app.ui.digital_saving.body.DigitalSavingsBodyScreen.<anonymous>.<anonymous>.<anonymous> (DigitalSavingsBodyScreen.kt:52)");
            }
            int iA = i13 + (abstractC3745h1.A() * i11);
            if (iA < i12) {
                interfaceC3901q.Y(9106550);
                C3126q1.b(str, s4.f.a(e3.n(l.b(x3.h(m.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), i.j(4)), b3.g.f()), null, null, null, null, null, interfaceC3901q, 0, R.styleable.AppCompatTheme_windowMinWidthMajor);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(9450712);
                f(iA % i11, null, str2, interfaceC3901q, 0, 2);
                interfaceC3901q.R();
            }
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 l(String str, String str2, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        h(str, str2, i11, i12, interfaceC3901q, C3905q3.a(i13 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(int i11) {
        return i11;
    }
}
