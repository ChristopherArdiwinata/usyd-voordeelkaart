package kotlin;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.adyen.threeds2.R;
import h5.h0;
import kotlin.C2517a3;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.af;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import o4.m;
import q30.b;
import u4.e;
import u5.g0;
import u5.i0;
import v4.t1;
import x4.f;
import z30.l;

/* JADX INFO: compiled from: KVSwitch.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "checked", "Lo4/m;", "modifier", "Lkotlin/Function0;", "Ll30/j0;", "onToggle", "e", "(ZLo4/m;Lz30/a;Lz3/q;II)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class af {

    /* JADX INFO: compiled from: KVSwitch.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z30.a<j0> f71506a;

        a(z30.a<j0> aVar) {
            this.f71506a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b(z30.a aVar, e eVar) {
            aVar.invoke();
            return j0.f45804a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(h0 h0Var, Continuation<? super j0> continuation) {
            final z30.a<j0> aVar = this.f71506a;
            Object objK = C2517a3.k(h0Var, null, null, null, new l() { // from class: tb0.ze
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return af.a.b(aVar, (e) obj);
                }
            }, continuation, 7, null);
            return objK == b.f() ? objK : j0.f45804a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final boolean r20, o4.m r21, z30.a<l30.j0> r22, kotlin.InterfaceC3901q r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.af.e(boolean, o4.m, z30.a, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 g(i0 semantics) {
        s.i(semantics, "$this$semantics");
        g0.p0(semantics, u5.l.INSTANCE.g());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 h(boolean z11, float f11, InterfaceC3928t5 interfaceC3928t5, f Canvas) {
        s.i(Canvas, "$this$Canvas");
        long jZ = z11 ? ce0.a.z() : ce0.a.g();
        f.e2(Canvas, jZ, 0L, 0L, u4.a.b((((long) Float.floatToRawIntBits(Canvas.O1(f11))) & 4294967295L) | (((long) Float.floatToRawIntBits(Canvas.O1(f11))) << 32)), null, 0.0f, null, 0, 246, null);
        f.Z0(Canvas, t1.d(4294967295L), Canvas.O1(f11), e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.a() & 4294967295L)) / 2)) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) interfaceC3928t5.getValue()).floatValue())) << 32)), 0.0f, null, null, 0, R.styleable.AppCompatTheme_windowFixedHeightMajor, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(boolean z11, m mVar, z30.a aVar, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        e(z11, mVar, aVar, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return j0.f45804a;
    }
}
