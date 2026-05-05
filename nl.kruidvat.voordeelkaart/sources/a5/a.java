package a5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import l6.t;
import l6.u;
import v4.c1;
import v4.f3;
import v4.g3;
import v4.h3;
import v4.l1;
import v4.n1;
import v4.r1;
import v4.s1;
import x4.a;

/* JADX INFO: compiled from: DrawCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0006\u0010\u001c\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"La5/a;", "", "<init>", "()V", "Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V", "Lv4/g3;", "config", "Ll6/s;", "size", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Lkotlin/Function1;", "block", "b", "(IJLl6/e;Ll6/u;Lz30/l;)V", "target", "", "alpha", "Lv4/s1;", "colorFilter", "c", "(Lx4/f;FLv4/s1;)V", "Lv4/f3;", "Lv4/f3;", "d", "()Lv4/f3;", "setMCachedImage", "(Lv4/f3;)V", "getMCachedImage$annotations", "mCachedImage", "Lv4/l1;", "Lv4/l1;", "cachedCanvas", "Ll6/e;", "scopeDensity", "Ll6/u;", "e", "J", "f", "I", "Lx4/a;", "g", "Lx4/a;", "cacheScope", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private f3 mCachedImage;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private l1 cachedCanvas;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private l6.e scopeDensity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection = u.Ltr;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long size = l6.s.INSTANCE.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int config = g3.INSTANCE.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final x4.a cacheScope = new x4.a();

    private final void a(x4.f fVar) {
        x4.f.i0(fVar, r1.INSTANCE.a(), 0L, 0L, 0.0f, null, null, c1.INSTANCE.a(), 62, null);
    }

    public final void b(int config, long size, l6.e density, u layoutDirection, z30.l<? super x4.f, j0> block) {
        this.scopeDensity = density;
        this.layoutDirection = layoutDirection;
        f3 f3VarB = this.mCachedImage;
        l1 l1VarA = this.cachedCanvas;
        if (f3VarB == null || l1VarA == null || ((int) (size >> 32)) > f3VarB.c() || ((int) (size & 4294967295L)) > f3VarB.b() || !g3.i(this.config, config)) {
            f3VarB = h3.b((int) (size >> 32), (int) (4294967295L & size), config, false, null, 24, null);
            l1VarA = n1.a(f3VarB);
            this.mCachedImage = f3VarB;
            this.cachedCanvas = l1VarA;
            this.config = config;
        }
        this.size = size;
        x4.a aVar = this.cacheScope;
        long jE = t.e(size);
        a.DrawParams drawParams = aVar.getDrawParams();
        l6.e density2 = drawParams.getDensity();
        u layoutDirection2 = drawParams.getLayoutDirection();
        l1 canvas = drawParams.getCanvas();
        long size2 = drawParams.getSize();
        a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(density);
        drawParams2.k(layoutDirection);
        drawParams2.i(l1VarA);
        drawParams2.l(jE);
        l1VarA.q();
        a(aVar);
        block.invoke(aVar);
        l1VarA.n();
        a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density2);
        drawParams3.k(layoutDirection2);
        drawParams3.i(canvas);
        drawParams3.l(size2);
        f3VarB.a();
    }

    public final void c(x4.f target, float alpha, s1 colorFilter) {
        f3 f3Var = this.mCachedImage;
        if (!(f3Var != null)) {
            k5.a.c("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        x4.f.q1(target, f3Var, 0L, this.size, 0L, 0L, alpha, null, colorFilter, 0, 0, 858, null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final f3 getMCachedImage() {
        return this.mCachedImage;
    }
}
