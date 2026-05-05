package kotlin;

import android.graphics.Rect;
import androidx.core.view.WindowInsetsCompat;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import f2.f1;
import f2.j0;
import f2.q;
import f2.q0;
import java.util.List;
import kotlin.InterfaceC2441r2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: l5.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015¨\u0006\u0017"}, d2 = {"Ll5/c2;", "Ll5/q2;", "rulerProvider", "Ll30/j0;", "c", "(Ll5/c2;Ll5/q2;)V", "Ll5/u1;", "rulers", "Ll5/m2;", "insets", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "b", "(Ll5/c2;Ll5/u1;JII)V", "Lf2/q;", "Ll5/r2;", "a", "Lf2/q;", "WindowInsetsTypeMap", "", "[Ll5/r2;", "AnimatableInsetsRulers", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2449t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q<InterfaceC2441r2> f46132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2441r2[] f46133b;

    static {
        j0 j0Var = new j0(8);
        int iH = WindowInsetsCompat.p.h();
        InterfaceC2441r2.Companion companion = InterfaceC2441r2.INSTANCE;
        j0Var.r(iH, companion.f());
        j0Var.r(WindowInsetsCompat.p.g(), companion.e());
        j0Var.r(WindowInsetsCompat.p.b(), companion.a());
        j0Var.r(WindowInsetsCompat.p.d(), companion.c());
        j0Var.r(WindowInsetsCompat.p.j(), companion.g());
        j0Var.r(WindowInsetsCompat.p.f(), companion.d());
        j0Var.r(WindowInsetsCompat.p.k(), companion.h());
        j0Var.r(WindowInsetsCompat.p.c(), companion.b());
        f46132a = j0Var;
        f46133b = new InterfaceC2441r2[]{companion.f(), companion.e(), companion.a(), companion.h(), companion.g(), companion.d(), companion.c(), companion.i(), companion.b()};
    }

    private static final void b(InterfaceC2381c2 interfaceC2381c2, InterfaceC2452u1 interfaceC2452u1, long j11, int i11, int i12) {
        if (C2421m2.b(j11, C2425n2.a())) {
            return;
        }
        interfaceC2381c2.h1(interfaceC2452u1.getLeft(), (int) ((j11 >>> 48) & 65535));
        interfaceC2381c2.h1(interfaceC2452u1.getTop(), (int) ((j11 >>> 32) & 65535));
        interfaceC2381c2.h1(interfaceC2452u1.getRight(), i11 - ((int) ((j11 >>> 16) & 65535)));
        interfaceC2381c2.h1(interfaceC2452u1.getBottom(), i12 - ((int) (j11 & 65535)));
    }

    public static final void c(InterfaceC2381c2 interfaceC2381c2, InterfaceC2437q2 interfaceC2437q2) {
        long jB = interfaceC2381c2.D().b();
        f1<Object, C2453u2> f1VarI = interfaceC2437q2.Y0().i();
        int i11 = (int) (jB >> 32);
        int i12 = (int) (jB & 4294967295L);
        InterfaceC2441r2[] interfaceC2441r2Arr = f46133b;
        int length = interfaceC2441r2Arr.length;
        int i13 = 0;
        while (i13 < length) {
            InterfaceC2441r2 interfaceC2441r2 = interfaceC2441r2Arr[i13];
            C2453u2 c2453u2E = f1VarI.e(interfaceC2441r2);
            s.f(c2453u2E);
            C2453u2 c2453u2 = c2453u2E;
            InterfaceC2381c2 interfaceC2381c22 = interfaceC2381c2;
            b(interfaceC2381c22, interfaceC2441r2.getCurrent(), c2453u2.getCurrent(), i11, i12);
            if (c2453u2.g()) {
                b(interfaceC2381c22, c2453u2.getSource(), c2453u2.getSourceValueInsets(), i11, i12);
                b(interfaceC2381c22, c2453u2.getTarget(), c2453u2.getTargetValueInsets(), i11, i12);
            }
            b(interfaceC2381c22, interfaceC2441r2.getMaximum(), c2453u2.getMaximum(), i11, i12);
            i13++;
            interfaceC2381c2 = interfaceC2381c22;
        }
        InterfaceC2381c2 interfaceC2381c23 = interfaceC2381c2;
        q0<InterfaceC3848i2<Rect>> q0VarP1 = interfaceC2437q2.p1();
        if (q0VarP1.h()) {
            List<InterfaceC2452u1> listK1 = interfaceC2437q2.k1();
            Object[] objArr = q0VarP1.content;
            int i14 = q0VarP1._size;
            for (int i15 = 0; i15 < i14; i15++) {
                InterfaceC3848i2 interfaceC3848i2 = (InterfaceC3848i2) objArr[i15];
                InterfaceC2452u1 interfaceC2452u1 = listK1.get(i15);
                Rect rect = (Rect) interfaceC3848i2.getValue();
                interfaceC2381c23.h1(interfaceC2452u1.getLeft(), rect.left);
                interfaceC2381c23.h1(interfaceC2452u1.getTop(), rect.top);
                interfaceC2381c23.h1(interfaceC2452u1.getRight(), rect.right);
                interfaceC2381c23.h1(interfaceC2452u1.getBottom(), rect.bottom);
            }
        }
    }
}
