package nc;

import ac.DecodeResult;
import ac.j;
import ac.k;
import ac.u;
import android.content.Context;
import cc.SourceFetchResult;
import com.adyen.threeds2.R;
import f70.y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import lc.Options;
import nc.c;
import sc.q;
import wb.n;
import wb.v;
import z30.l;

/* JADX INFO: compiled from: SvgDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 &2\u00020\u0001:\u0002\u0016\u0013BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR'\u0010\f\u001a\u0012\u0012\b\u0012\u00060\tj\u0002`\n\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lnc/g;", "Lac/k;", "Lac/u;", "source", "Llc/m;", "options", "Lnc/c$a;", "parser", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "", "density", "", "useViewBoundsAsIntrinsicSize", "renderToBitmap", "<init>", "(Lac/u;Llc/m;Lnc/c$a;Lz30/l;ZZ)V", "Lac/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lac/u;", "b", "Llc/m;", "c", "Lnc/c$a;", "getParser", "()Lnc/c$a;", "d", "Lz30/l;", "getDensity", "()Lz30/l;", "e", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "f", "getRenderToBitmap", "g", "coil-svg_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements k {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l<Context, Float> f52185h = new l() { // from class: nc.d
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(g.e((Context) obj));
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l<Context, Float> f52186i = new l() { // from class: nc.e
        @Override // z30.l
        public final Object invoke(Object obj) {
            return Float.valueOf(g.f((Context) obj));
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final u source;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Options options;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c.a parser;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final l<Context, Float> density;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean useViewBoundsAsIntrinsicSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final boolean renderToBitmap;

    /* JADX WARN: Multi-variable type inference failed */
    public g(u uVar, Options options, c.a aVar, l<? super Context, Float> lVar, boolean z11, boolean z12) {
        this.source = uVar;
        this.options = options;
        this.parser = aVar;
        this.density = lVar;
        this.useViewBoundsAsIntrinsicSize = z11;
        this.renderToBitmap = z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(Context context) {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(Context context) {
        return oc.d.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DecodeResult g(g gVar) throws Throwable {
        Throwable th2;
        c cVarA;
        float fC;
        float fB;
        jf0.g gVarG1 = gVar.source.G1();
        try {
            cVarA = gVar.parser.a(gVarG1);
            if (gVarG1 != null) {
                try {
                    gVarG1.close();
                    th2 = null;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } else {
                th2 = null;
            }
        } catch (Throwable th4) {
            if (gVarG1 != null) {
                try {
                    gVarG1.close();
                } catch (Throwable th5) {
                    l30.g.a(th4, th5);
                }
            }
            th2 = th4;
            cVarA = null;
        }
        if (th2 != null) {
            throw th2;
        }
        c.ViewBox viewBoxG = cVarA.g();
        if (!gVar.useViewBoundsAsIntrinsicSize || viewBoxG == null) {
            fC = cVarA.c();
            fB = cVarA.b();
        } else {
            fC = i.b(viewBoxG);
            fB = i.a(viewBoxG);
        }
        if (mc.h.b(gVar.options.getSize())) {
            float fFloatValue = gVar.density.invoke(gVar.options.getContext()).floatValue();
            if (fC > 0.0f) {
                fC *= fFloatValue;
            }
            if (fB > 0.0f) {
                fB *= fFloatValue;
            }
        }
        long jB = j.b(fC > 0.0f ? b40.a.e(fC) : 512, fB > 0.0f ? b40.a.e(fB) : 512, gVar.options.getSize(), gVar.options.getScale(), lc.g.e(gVar.options));
        int iC = q.c(jB);
        int iD = q.d(jB);
        if (fC > 0.0f && fB > 0.0f) {
            float fE = j.e(fC, fB, iC, iD, gVar.options.getScale());
            iC = (int) (fE * fC);
            iD = (int) (fE * fB);
            if (viewBoxG == null) {
                cVarA.f(new c.ViewBox(0.0f, 0.0f, fC, fB));
            }
        }
        cVarA.a("100%");
        cVarA.e("100%");
        cVarA.d(gVar.options);
        n nVarH = cVarA.h(iC, iD);
        if (gVar.renderToBitmap) {
            nVarH = v.d(v.g(nVarH, 0, 0, 3, null), false, 1, null);
        }
        return new DecodeResult(nVarH, gVar.renderToBitmap);
    }

    @Override // ac.k
    public Object a(Continuation<? super DecodeResult> continuation) {
        return y1.b(p30.i.f60821a, new z30.a() { // from class: nc.f
            @Override // z30.a
            public final Object invoke() {
                return g.g(this.f52183a);
            }
        }, continuation);
    }

    /* JADX INFO: compiled from: SvgDecoder.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rB'\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR'\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, d2 = {"Lnc/g$b;", "Lac/k$a;", "Lnc/c$a;", "parser", "Lkotlin/Function1;", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "", "density", "", "useViewBoundsAsIntrinsicSize", "renderToBitmap", "<init>", "(Lnc/c$a;Lz30/l;ZZ)V", "scaleToDensity", "(ZZZ)V", "Lcc/o;", "result", "b", "(Lcc/o;)Z", "Llc/m;", "options", "Lwb/s;", "imageLoader", "Lac/k;", "a", "(Lcc/o;Llc/m;Lwb/s;)Lac/k;", "Lnc/c$a;", "getParser", "()Lnc/c$a;", "Lz30/l;", "getDensity", "()Lz30/l;", "c", "Z", "getUseViewBoundsAsIntrinsicSize", "()Z", "d", "getRenderToBitmap", "coil-svg_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final c.a parser;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final l<Context, Float> density;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean useViewBoundsAsIntrinsicSize;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final boolean renderToBitmap;

        /* JADX WARN: Multi-variable type inference failed */
        public b(c.a aVar, l<? super Context, Float> lVar, boolean z11, boolean z12) {
            this.parser = aVar;
            this.density = lVar;
            this.useViewBoundsAsIntrinsicSize = z11;
            this.renderToBitmap = z12;
        }

        private final boolean b(SourceFetchResult result) {
            return s.e(result.getMimeType(), "image/svg+xml") || a.a(j.f1507a, result.getSource().G1());
        }

        @Override // ac.k.a
        public k a(SourceFetchResult result, Options options, wb.s imageLoader) {
            if (b(result)) {
                return new g(result.getSource(), options, this.parser, this.density, this.useViewBoundsAsIntrinsicSize, this.renderToBitmap);
            }
            return null;
        }

        public /* synthetic */ b(boolean z11, boolean z12, boolean z13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? true : z11, (i11 & 2) != 0 ? true : z12, (i11 & 4) != 0 ? false : z13);
        }

        public b(boolean z11, boolean z12, boolean z13) {
            this(c.a.f52176b0, z13 ? g.f52186i : g.f52185h, z11, z12);
        }
    }
}
