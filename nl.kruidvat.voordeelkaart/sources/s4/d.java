package s4;

import com.adyen.threeds2.R;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import l30.j0;
import n5.h1;
import n5.k1;
import n5.l1;
import o4.m;
import v4.a3;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B#\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0012J\u0013\u0010\u0019\u001a\u00020\u0010*\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#RB\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u0010;\u001a\u0002088F¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Ls4/d;", "Lo4/m$c;", "Ls4/c;", "Ln5/k1;", "Ls4/b;", "Ls4/e;", "cacheDrawScope", "Lkotlin/Function1;", "Ls4/l;", "block", "<init>", "(Ls4/e;Lz30/l;)V", "Lx4/c;", "contentDrawScope", "b3", "(Lx4/c;)Ls4/l;", "Ll30/j0;", "J2", "()V", "K2", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "M0", "i1", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "v0", "l", "(Lx4/c;)V", "p", "Ls4/e;", "", "q", "Z", "isCacheValid", "Ls4/v;", "r", "Ls4/v;", "cachedGraphicsContext", "value", "x", "Lz30/l;", "Z2", "()Lz30/l;", "c3", "(Lz30/l;)V", "Ll6/e;", "getDensity", "()Ll6/e;", "density", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "layoutDirection", "Lu4/k;", "a", "()J", "size", "Lv4/a3;", "a3", "()Lv4/a3;", "graphicsContext", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d extends m.c implements c, k1, s4.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final e cacheDrawScope;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isCacheValid;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private v cachedGraphicsContext;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super e, l> block;

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv4/a3;", "a", "()Lv4/a3;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<a3> {
        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a3 invoke() {
            return d.this.a3();
        }
    }

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f67054c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e eVar) {
            super(0);
            this.f67054c = eVar;
        }

        public final void a() {
            d.this.Z2().invoke(this.f67054c);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    public d(e eVar, z30.l<? super e, l> lVar) {
        this.cacheDrawScope = eVar;
        this.block = lVar;
        eVar.l(this);
        eVar.u(new a());
    }

    private final l b3(x4.c contentDrawScope) {
        if (!this.isCacheValid) {
            e eVar = this.cacheDrawScope;
            eVar.s(null);
            eVar.o(contentDrawScope);
            l1.a(this, new b(eVar));
            if (eVar.getDrawResult() == null) {
                k5.a.d("DrawResult not defined, did you forget to call onDraw?");
                throw new KotlinNothingValueException();
            }
            this.isCacheValid = true;
        }
        l drawResult = this.cacheDrawScope.getDrawResult();
        kotlin.jvm.internal.s.f(drawResult);
        return drawResult;
    }

    @Override // n5.j, n5.w1
    public void H() {
        i1();
    }

    @Override // n5.t
    public void H1() {
        i1();
    }

    @Override // o4.m.c
    public void J2() {
        super.J2();
        v vVar = this.cachedGraphicsContext;
        if (vVar != null) {
            vVar.d();
        }
    }

    @Override // o4.m.c
    public void K2() {
        super.K2();
        i1();
    }

    @Override // n5.k1
    public void M0() {
        i1();
    }

    public final z30.l<e, l> Z2() {
        return this.block;
    }

    @Override // s4.b
    public long a() {
        return l6.t.e(n5.k.l(this, h1.a(4)).b());
    }

    public final a3 a3() {
        v vVar = this.cachedGraphicsContext;
        if (vVar == null) {
            vVar = new v();
            this.cachedGraphicsContext = vVar;
        }
        if (vVar.getGraphicsContext() == null) {
            vVar.e(n5.k.n(this));
        }
        return vVar;
    }

    public final void c3(z30.l<? super e, l> lVar) {
        this.block = lVar;
        i1();
    }

    @Override // s4.b
    public l6.e getDensity() {
        return n5.k.m(this);
    }

    @Override // s4.b
    public l6.u getLayoutDirection() {
        return n5.k.p(this);
    }

    @Override // s4.c
    public void i1() {
        v vVar = this.cachedGraphicsContext;
        if (vVar != null) {
            vVar.d();
        }
        this.isCacheValid = false;
        this.cacheDrawScope.s(null);
        n5.u.a(this);
    }

    @Override // n5.t
    public void l(x4.c cVar) {
        b3(cVar).a().invoke(cVar);
    }

    @Override // n5.j
    public void v0() {
        i1();
    }
}
