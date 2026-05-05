package n2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC2414l;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import n2.k1;
import z4.BitmapPainter;

/* JADX INFO: compiled from: Image.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a_\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aU\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lv4/f3;", "bitmap", "", "contentDescription", "Lo4/m;", "modifier", "Lo4/e;", "alignment", "Ll5/l;", "contentScale", "", "alpha", "Lv4/s1;", "colorFilter", "Lv4/y2;", "filterQuality", "Ll30/j0;", "f", "(Lv4/f3;Ljava/lang/String;Lo4/m;Lo4/e;Ll5/l;FLv4/s1;ILz3/q;II)V", "Lz4/c;", "painter", "c", "(Lz4/c;Ljava/lang/String;Lo4/m;Lo4/e;Ll5/l;FLv4/s1;Lz3/q;II)V", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1 {

    /* JADX INFO: compiled from: Image.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f50686a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l30.j0 c(AbstractC2444s1.a aVar) {
            return l30.j0.f45804a;
        }

        @Override // kotlin.InterfaceC2455v0
        public final InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            return InterfaceC2461x0.U1(interfaceC2461x0, l6.c.n(j11), l6.c.m(j11), null, new z30.l() { // from class: n2.j1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return k1.a.c((AbstractC2444s1.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final z4.c r17, final java.lang.String r18, o4.m r19, o4.e r20, kotlin.InterfaceC2414l r21, float r22, v4.s1 r23, kotlin.InterfaceC3901q r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.k1.c(z4.c, java.lang.String, o4.m, o4.e, l5.l, float, v4.s1, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 d(String str, u5.i0 i0Var) {
        u5.g0.b0(i0Var, str);
        u5.g0.p0(i0Var, u5.l.INSTANCE.e());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(z4.c cVar, String str, o4.m mVar, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, v4.s1 s1Var, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        c(cVar, str, mVar, eVar, interfaceC2414l, f11, s1Var, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    public static final void f(v4.f3 f3Var, String str, o4.m mVar, o4.e eVar, InterfaceC2414l interfaceC2414l, float f11, v4.s1 s1Var, int i11, InterfaceC3901q interfaceC3901q, int i12, int i13) {
        o4.m mVar2 = (i13 & 4) != 0 ? o4.m.INSTANCE : mVar;
        o4.e eVarE = (i13 & 8) != 0 ? o4.e.INSTANCE.e() : eVar;
        InterfaceC2414l interfaceC2414lE = (i13 & 16) != 0 ? InterfaceC2414l.INSTANCE.e() : interfaceC2414l;
        float f12 = (i13 & 32) != 0 ? 1.0f : f11;
        v4.s1 s1Var2 = (i13 & 64) != 0 ? null : s1Var;
        int iB = (i13 & 128) != 0 ? x4.f.INSTANCE.b() : i11;
        if (C3804c0.m()) {
            C3804c0.q(-1396260732, i12, -1, "androidx.compose.foundation.Image (Image.kt:156)");
        }
        boolean zX = interfaceC3901q.X(f3Var);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = z4.b.b(f3Var, 0L, 0L, iB, 6, null);
            interfaceC3901q.w(objE);
        }
        c((BitmapPainter) objE, str, mVar2, eVarE, interfaceC2414lE, f12, s1Var2, interfaceC3901q, BitmapPainter.f91904o | (i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (i12 & 3670016), 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
    }
}
