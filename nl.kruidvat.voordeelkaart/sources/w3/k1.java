package w3;

import com.adyen.threeds2.R;
import i2.CubicBezierEasing;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0014"}, d2 = {"Li2/b;", "Ll6/i;", "target", "Lr2/j;", "from", "to", "Ll30/j0;", "d", "(Li2/b;FLr2/j;Lr2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/e0;", "a", "Li2/e0;", "OutgoingSpecEasing", "Li2/t2;", "b", "Li2/t2;", "DefaultIncomingSpec", "c", "DefaultOutgoingSpec", "HoveredOutgoingSpec", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i2.e0 f82594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i2.t2<l6.i> f82595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i2.t2<l6.i> f82596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i2.t2<l6.i> f82597d;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        f82594a = cubicBezierEasing;
        f82595b = new i2.t2<>(R.styleable.AppCompatTheme_windowFixedHeightMajor, 0, i2.g0.d(), 2, null);
        f82596c = new i2.t2<>(150, 0, cubicBezierEasing, 2, null);
        f82597d = new i2.t2<>(R.styleable.AppCompatTheme_windowFixedHeightMajor, 0, cubicBezierEasing, 2, null);
    }

    public static final Object d(i2.b<l6.i, ?> bVar, float f11, r2.j jVar, r2.j jVar2, Continuation<? super l30.j0> continuation) {
        i2.k<l6.i> kVarA = jVar2 != null ? j1.f82589a.a(jVar2) : jVar != null ? j1.f82589a.b(jVar) : null;
        if (kVarA != null) {
            Object objH = i2.b.h(bVar, l6.i.d(f11), kVarA, null, null, continuation, 12, null);
            return objH == q30.b.f() ? objH : l30.j0.f45804a;
        }
        Object objX = bVar.x(l6.i.d(f11), continuation);
        return objX == q30.b.f() ? objX : l30.j0.f45804a;
    }
}
