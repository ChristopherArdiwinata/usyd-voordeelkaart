package kotlin;

import androidx.compose.ui.window.b;
import com.adyen.threeds2.R;
import kotlin.C3457q1;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import t2.s;
import t2.x3;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import w3.b2;
import w3.c2;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AlertDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lv3/q1;", "Lv3/h0;", "<init>", "()V", "Lv3/i0;", "Ll30/j0;", "a", "(Lv3/i0;Lz3/q;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3457q1 implements InterfaceC3321h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3457q1 f79092a = new C3457q1();

    /* JADX INFO: renamed from: v3.q1$a */
    /* JADX INFO: compiled from: AlertDialog.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C3336i0 f79093a;

        a(C3336i0 c3336i0) {
            this.f79093a = c3336i0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(String str, i0 i0Var) {
            g0.l0(i0Var, str);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1163527043, i11, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog.<anonymous> (AlertDialog.kt:165)");
            }
            b2.Companion companion = b2.INSTANCE;
            final String strA = c2.a(b2.a(C3357j6.f78348f), interfaceC3901q, 0);
            m mVarV = x3.v(this.f79093a.getModifier(), C3305g.v(), 0.0f, C3305g.u(), 0.0f, 10, null);
            m.Companion companion2 = m.INSTANCE;
            boolean zX = interfaceC3901q.X(strA);
            Object objE = interfaceC3901q.E();
            if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.p1
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3457q1.a.c(strA, (i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarX = mVarV.x(w.d(companion2, false, (l) objE, 1, null));
            C3336i0 c3336i0 = this.f79093a;
            InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), true);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarX);
            g.Companion companion3 = g.INSTANCE;
            z30.a<g> aVarB = companion3.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion3.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion3.f());
            p<g, Integer, j0> pVarC = companion3.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion3.e());
            y yVar = y.f70889a;
            c3336i0.a().invoke(interfaceC3901q, 0);
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            b(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    private C3457q1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(C3457q1 c3457q1, C3336i0 c3336i0, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        c3457q1.a(c3336i0, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC3321h0
    public void a(final C3336i0 c3336i0, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1565826668);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.X(c3336i0) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if (interfaceC3901qJ.q((i12 & 3) != 2, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1565826668, i12, -1, "androidx.compose.material3.DefaultBasicAlertDialogOverride.BasicAlertDialog (AlertDialog.kt:163)");
            }
            b.a(c3336i0.c(), c3336i0.getProperties(), h4.m.e(1163527043, true, new a(c3336i0), interfaceC3901qJ, 54), interfaceC3901qJ, 384, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.o1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3457q1.c(this.f78779a, c3336i0, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
