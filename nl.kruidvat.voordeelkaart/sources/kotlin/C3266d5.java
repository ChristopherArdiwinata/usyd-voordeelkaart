package kotlin;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import f70.o0;
import i2.o;
import java.util.UUID;
import k4.d;
import kotlin.AbstractC3818e0;
import kotlin.C3266d5;
import kotlin.C3804c0;
import kotlin.C3812d1;
import kotlin.C3833g1;
import kotlin.C3837g5;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3805c1;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import l6.u;
import n5.g;
import o4.e;
import o4.k;
import o4.m;
import p30.i;
import t2.s;
import t2.y;
import u5.g0;
import u5.i0;
import u5.w;
import v4.r1;
import v4.t1;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.d5, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ModalBottomSheet.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "Ll30/j0;", "onDismissRequest", "Lv4/r1;", "contentColor", "Lv3/x4;", "properties", "Li2/b;", "", "Li2/o;", "predictiveBackProgress", "content", "e", "(Lz30/a;JLv3/x4;Li2/b;Lz30/p;Lz3/q;I)V", "Landroid/view/View;", "", "m", "(Landroid/view/View;)Z", "l", "(J)Z", "currentContent", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3266d5 {

    /* JADX INFO: renamed from: v3.d5$a */
    /* JADX INFO: compiled from: ModalBottomSheet.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<p<InterfaceC3901q, Integer, j0>> f77694a;

        /* JADX WARN: Multi-variable type inference failed */
        a(InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
            this.f77694a = interfaceC3928t5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 c(i0 i0Var) {
            g0.h(i0Var);
            return j0.f45804a;
        }

        public final void b(InterfaceC3901q interfaceC3901q, int i11) {
            if (!interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-1051373467, i11, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:392)");
            }
            m.Companion companion = m.INSTANCE;
            Object objE = interfaceC3901q.E();
            if (objE == InterfaceC3901q.INSTANCE.a()) {
                objE = new l() { // from class: v3.c5
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return C3266d5.a.c((i0) obj);
                    }
                };
                interfaceC3901q.w(objE);
            }
            m mVarD = w.d(companion, false, (l) objE, 1, null);
            InterfaceC3928t5<p<InterfaceC3901q, Integer, j0>> interfaceC3928t5 = this.f77694a;
            InterfaceC2455v0 interfaceC2455v0I = s.i(e.INSTANCE.o(), false);
            int iA = C3873m.a(interfaceC3901q, 0);
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            m mVarE = k.e(interfaceC3901q, mVarD);
            g.Companion companion2 = g.INSTANCE;
            z30.a<g> aVarB = companion2.b();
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
            C3970z5.i(interfaceC3901qC, interfaceC2455v0I, companion2.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion2.f());
            p<g, Integer, j0> pVarC = companion2.c();
            if (interfaceC3901qC.getInserting() || !kotlin.jvm.internal.s.e(interfaceC3901qC.E(), Integer.valueOf(iA))) {
                interfaceC3901qC.w(Integer.valueOf(iA));
                interfaceC3901qC.f(Integer.valueOf(iA), pVarC);
            }
            C3970z5.i(interfaceC3901qC, mVarE, companion2.e());
            y yVar = y.f70889a;
            C3266d5.f(interfaceC3928t5).invoke(interfaceC3901q, 0);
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

    /* JADX INFO: renamed from: v3.d5$b */
    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"v3/d5$b", "Lz3/c1;", "Ll30/j0;", "d", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC3805c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DialogC3532v3 f77695a;

        public b(DialogC3532v3 dialogC3532v3) {
            this.f77695a = dialogC3532v3;
        }

        @Override // kotlin.InterfaceC3805c1
        public void d() {
            this.f77695a.dismiss();
            this.f77695a.g();
        }
    }

    public static final void e(final z30.a<j0> aVar, final long j11, final C3561x4 c3561x4, final i2.b<Float, o> bVar, final p<? super InterfaceC3901q, ? super Integer, j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        C3561x4 c3561x42;
        int i13;
        int i14;
        final u uVar;
        boolean z11;
        Object obj;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(766784632);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.G(aVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.e(j11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            c3561x42 = c3561x4;
            i12 |= interfaceC3901qJ.X(c3561x42) ? 256 : 128;
        } else {
            c3561x42 = c3561x4;
        }
        if ((i11 & 3072) == 0) {
            i12 |= (i11 & 4096) == 0 ? interfaceC3901qJ.X(bVar) : interfaceC3901qJ.G(bVar) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 16384 : 8192;
        }
        if (interfaceC3901qJ.q((i12 & 9363) != 9362, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(766784632, i12, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:369)");
            }
            View view = (View) interfaceC3901qJ.Q(AndroidCompositionLocals_androidKt.h());
            l6.e eVar = (l6.e) interfaceC3901qJ.Q(c1.h());
            u uVar2 = (u) interfaceC3901qJ.Q(c1.n());
            AbstractC3818e0 abstractC3818e0E = C3873m.e(interfaceC3901qJ, 0);
            InterfaceC3928t5 interfaceC3928t5P = C3837g5.p(pVar, interfaceC3901qJ, (i12 >> 12) & 14);
            Object[] objArr = new Object[0];
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new z30.a() { // from class: v3.y4
                    @Override // z30.a
                    public final Object invoke() {
                        return C3266d5.i();
                    }
                };
                interfaceC3901qJ.w(objE);
            }
            UUID uuid = (UUID) d.f(objArr, (z30.a) objE, interfaceC3901qJ, 48);
            Object objE2 = interfaceC3901qJ.E();
            if (objE2 == companion.a()) {
                objE2 = C3833g1.j(i.f60821a, interfaceC3901qJ);
                interfaceC3901qJ.w(objE2);
            }
            o0 o0Var = (o0) objE2;
            boolean zX = interfaceC3901qJ.X(view) | interfaceC3901qJ.X(eVar);
            Object objE3 = interfaceC3901qJ.E();
            if (zX || objE3 == companion.a()) {
                i13 = i12;
                i14 = 256;
                DialogC3532v3 dialogC3532v3 = new DialogC3532v3(aVar, c3561x42, j11, view, uVar2, eVar, uuid, bVar, o0Var, null);
                uVar = uVar2;
                z11 = true;
                dialogC3532v3.h(abstractC3818e0E, h4.m.c(-1051373467, true, new a(interfaceC3928t5P)));
                interfaceC3901qJ.w(dialogC3532v3);
                obj = dialogC3532v3;
            } else {
                i13 = i12;
                uVar = uVar2;
                z11 = true;
                i14 = 256;
                obj = objE3;
            }
            final DialogC3532v3 dialogC3532v32 = (DialogC3532v3) obj;
            boolean zG = interfaceC3901qJ.G(dialogC3532v32);
            Object objE4 = interfaceC3901qJ.E();
            if (zG || objE4 == companion.a()) {
                objE4 = new l() { // from class: v3.z4
                    @Override // z30.l
                    public final Object invoke(Object obj2) {
                        return C3266d5.j(dialogC3532v32, (C3812d1) obj2);
                    }
                };
                interfaceC3901qJ.w(objE4);
            }
            C3833g1.c(dialogC3532v32, (l) objE4, interfaceC3901qJ, 0);
            int i15 = i13;
            boolean zG2 = interfaceC3901qJ.G(dialogC3532v32) | ((i15 & 14) == 4 ? z11 : false) | ((i15 & 896) == i14 ? z11 : false) | ((i15 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 32 ? z11 : false) | interfaceC3901qJ.d(uVar.ordinal());
            Object objE5 = interfaceC3901qJ.E();
            if (zG2 || objE5 == companion.a()) {
                objE5 = new z30.a() { // from class: v3.a5
                    @Override // z30.a
                    public final Object invoke() {
                        return C3266d5.g(dialogC3532v32, aVar, c3561x4, j11, uVar);
                    }
                };
                interfaceC3901qJ.w(objE5);
            }
            C3833g1.h((z30.a) objE5, interfaceC3901qJ, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new p() { // from class: v3.b5
                @Override // z30.p
                public final Object invoke(Object obj2, Object obj3) {
                    return C3266d5.h(aVar, j11, c3561x4, bVar, pVar, i11, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p<InterfaceC3901q, Integer, j0> f(InterfaceC3928t5<? extends p<? super InterfaceC3901q, ? super Integer, j0>> interfaceC3928t5) {
        return (p) interfaceC3928t5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(DialogC3532v3 dialogC3532v3, z30.a aVar, C3561x4 c3561x4, long j11, u uVar) {
        dialogC3532v3.k(aVar, c3561x4, j11, uVar);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(z30.a aVar, long j11, C3561x4 c3561x4, i2.b bVar, p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        e(aVar, j11, c3561x4, bVar, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UUID i() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC3805c1 j(DialogC3532v3 dialogC3532v3, C3812d1 c3812d1) {
        dialogC3532v3.show();
        return new b(dialogC3532v3);
    }

    public static final boolean l(long j11) {
        return !r1.p(j11, r1.INSTANCE.g()) && ((double) t1.i(j11)) <= 0.5d;
    }

    public static final boolean m(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
