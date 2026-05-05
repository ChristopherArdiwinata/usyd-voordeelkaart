package kotlin;

import androidx.compose.ui.platform.c1;
import com.adyen.threeds2.R;
import i2.a0;
import i2.c0;
import i2.k;
import i2.l;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.e;

/* JADX INFO: renamed from: p2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\r\u001a\u00020\f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, d2 = {"Lp2/c;", "", "<init>", "()V", "T", "Lp2/q;", "state", "Lkotlin/Function1;", "", "positionalThreshold", "Li2/k;", "animationSpec", "Lp2/c3;", "c", "(Lp2/q;Lz30/l;Li2/k;Lz3/q;II)Lp2/c3;", "b", "Li2/k;", "f", "()Li2/k;", "SnapAnimationSpec", "Lz30/l;", "e", "()Lz30/l;", "PositionalThreshold", "Li2/a0;", "d", "Li2/a0;", "()Li2/a0;", "DecayAnimationSpec", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2523c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2523c f59503a = new C2523c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final k<Float> SnapAnimationSpec = l.l(0, 0, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final z30.l<Float, Float> PositionalThreshold = new z30.l() { // from class: p2.b
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(C2523c.b(((Float) obj).floatValue()));
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final a0<Float> DecayAnimationSpec = c0.c(0.0f, 0.0f, 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f59507e = 8;

    private C2523c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(float f11) {
        return f11 / 2.0f;
    }

    public final <T> InterfaceC2527c3 c(C2588q<T> c2588q, z30.l<? super Float, Float> lVar, k<Float> kVar, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 2) != 0) {
            lVar = PositionalThreshold;
        }
        if ((i12 & 4) != 0) {
            kVar = SnapAnimationSpec;
        }
        if (C3804c0.m()) {
            C3804c0.q(-952742024, i11, -1, "androidx.compose.foundation.gestures.AnchoredDraggableDefaults.flingBehavior (AnchoredDraggable.kt:1523)");
        }
        e eVar = (e) interfaceC3901q.Q(c1.h());
        boolean zX = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(c2588q)) || (i11 & 6) == 4) | interfaceC3901q.X(eVar) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.X(lVar)) || (i11 & 48) == 32) | interfaceC3901q.X(kVar);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C2553i.s(c2588q, eVar, lVar, kVar);
            interfaceC3901q.w(objE);
        }
        InterfaceC2527c3 interfaceC2527c3 = (InterfaceC2527c3) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2527c3;
    }

    public final a0<Float> d() {
        return DecayAnimationSpec;
    }

    public final z30.l<Float, Float> e() {
        return PositionalThreshold;
    }

    public final k<Float> f() {
        return SnapAnimationSpec;
    }
}
