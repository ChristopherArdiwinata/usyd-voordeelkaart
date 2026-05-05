package kotlin;

import com.adyen.threeds2.R;
import i2.CubicBezierEasing;
import i2.b;
import i2.g0;
import i2.k;
import i2.t2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import l6.i;
import r2.j;

/* JADX INFO: renamed from: p3.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Elevation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a>\u0010\u0007\u001a\u00020\u0006*\f\u0012\u0004\u0012\u00020\u0001\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0011"}, d2 = {"Li2/b;", "Ll6/i;", "target", "Lr2/j;", "from", "to", "Ll30/j0;", "d", "(Li2/b;FLr2/j;Lr2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li2/t2;", "a", "Li2/t2;", "DefaultIncomingSpec", "b", "DefaultOutgoingSpec", "c", "HoveredOutgoingSpec", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2773v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t2<i> f60762a = new t2<>(R.styleable.AppCompatTheme_windowFixedHeightMajor, 0, g0.d(), 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t2<i> f60763b = new t2<>(150, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final t2<i> f60764c = new t2<>(R.styleable.AppCompatTheme_windowFixedHeightMajor, 0, new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f), 2, null);

    public static final Object d(b<i, ?> bVar, float f11, j jVar, j jVar2, Continuation<? super j0> continuation) {
        k<i> kVarA = jVar2 != null ? C2767u1.f60743a.a(jVar2) : jVar != null ? C2767u1.f60743a.b(jVar) : null;
        if (kVarA != null) {
            Object objH = b.h(bVar, i.d(f11), kVarA, null, null, continuation, 12, null);
            return objH == q30.b.f() ? objH : j0.f45804a;
        }
        Object objX = bVar.x(i.d(f11), continuation);
        return objX == q30.b.f() ? objX : j0.f45804a;
    }
}
