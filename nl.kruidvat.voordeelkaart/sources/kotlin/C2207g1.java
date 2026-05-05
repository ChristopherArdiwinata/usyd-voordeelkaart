package kotlin;

import com.adyen.threeds2.R;
import i2.e;
import i2.k;
import i2.l;
import i2.m1;
import i2.u2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import l30.j0;
import v4.r1;

/* JADX INFO: renamed from: h2.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SingleValueAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"Lv4/r1;", "targetValue", "Li2/k;", "animationSpec", "", "label", "Lkotlin/Function1;", "Ll30/j0;", "finishedListener", "Lz3/t5;", "a", "(JLi2/k;Ljava/lang/String;Lz30/l;Lz3/q;II)Lz3/t5;", "Li2/m1;", "Li2/m1;", "colorDefaultSpring", "animation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2207g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m1<r1> f33783a = l.j(0.0f, 0.0f, null, 7, null);

    public static final InterfaceC3928t5<r1> a(long j11, k<r1> kVar, String str, z30.l<? super r1, j0> lVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            kVar = f33783a;
        }
        k<r1> kVar2 = kVar;
        if ((i12 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i12 & 8) != 0) {
            lVar = null;
        }
        z30.l<? super r1, j0> lVar2 = lVar;
        if (C3804c0.m()) {
            C3804c0.q(-451899108, i11, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zX = interfaceC3901q.X(r1.s(j11));
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = (u2) C2246u.a(r1.INSTANCE).invoke(r1.s(j11));
            interfaceC3901q.w(objE);
        }
        int i13 = i11 << 6;
        InterfaceC3928t5<r1> interfaceC3928t5F = e.f(r1.j(j11), (u2) objE, kVar2, null, str2, lVar2, interfaceC3901q, (i11 & 14) | ((i11 << 3) & 896) | (57344 & i13) | (i13 & 458752), 8);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3928t5F;
    }
}
