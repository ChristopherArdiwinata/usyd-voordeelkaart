package u3;

import com.adyen.threeds2.R;
import i2.g0;
import i2.t2;
import kotlin.Metadata;
import v4.u1;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0013\"\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lr2/k;", "interactionSource", "", "bounded", "Ll6/i;", "radius", "Lv4/u1;", "color", "Lkotlin/Function0;", "Lu3/c;", "rippleAlpha", "Ln5/j;", "c", "(Lr2/k;ZFLv4/u1;Lz30/a;)Ln5/j;", "Lr2/j;", "interaction", "Li2/k;", "", "d", "(Lr2/j;)Li2/k;", "e", "Li2/t2;", "a", "Li2/t2;", "DefaultTweenSpec", "material-ripple"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t2<Float> f75019a = new t2<>(15, 0, g0.e(), 2, null);

    public static final n5.j c(r2.k kVar, boolean z11, float f11, u1 u1Var, z30.a<RippleAlpha> aVar) {
        return l.d(kVar, z11, f11, u1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i2.k<Float> d(r2.j jVar) {
        return jVar instanceof r2.h ? f75019a : jVar instanceof r2.e ? new t2(45, 0, g0.e(), 2, null) : jVar instanceof r2.b ? new t2(45, 0, g0.e(), 2, null) : f75019a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i2.k<Float> e(r2.j jVar) {
        return jVar instanceof r2.h ? f75019a : jVar instanceof r2.e ? f75019a : jVar instanceof r2.b ? new t2(150, 0, g0.e(), 2, null) : f75019a;
    }
}
