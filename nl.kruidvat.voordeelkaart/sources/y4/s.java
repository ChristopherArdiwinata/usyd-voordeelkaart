package y4;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.j0;
import v4.e0;
import v4.l1;
import v4.m1;

/* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b&\b\u0001\u0018\u0000 H2\u00020\u0001:\u0001'B#\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ;\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b \u0010!J7\u0010(\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\"\u00107\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b'\u0010\u001d\"\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R*\u0010?\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u000b8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u00104\u001a\u0004\b=\u0010\u001d\"\u0004\b>\u00106R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Ly4/s;", "Landroid/view/View;", "ownerView", "Lv4/m1;", "canvasHolder", "Lx4/a;", "canvasDrawScope", "<init>", "(Landroid/view/View;Lv4/m1;Lx4/a;)V", "Landroid/graphics/Outline;", "outline", "", "c", "(Landroid/graphics/Outline;)Z", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "Ly4/c;", "parentLayer", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "drawBlock", "setDrawParams", "(Ll6/e;Ll6/u;Ly4/c;Lz30/l;)V", "invalidate", "()V", "hasOverlappingRendering", "()Z", "Landroid/graphics/Canvas;", "canvas", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "changed", "", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "forceLayout", "a", "Landroid/view/View;", "getOwnerView", "()Landroid/view/View;", "Lv4/m1;", "getCanvasHolder", "()Lv4/m1;", "Lx4/a;", "d", "Z", "setInvalidated", "(Z)V", "isInvalidated", "e", "Landroid/graphics/Outline;", "layerOutline", "value", "f", "getCanUseCompositingLayer$ui_graphics", "setCanUseCompositingLayer$ui_graphics", "canUseCompositingLayer", "g", "Ll6/e;", "h", "Ll6/u;", "i", "Lz30/l;", "j", "Ly4/c;", "k", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f89720l = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ViewOutlineProvider f89721m = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final View ownerView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final m1 canvasHolder;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final x4.a canvasDrawScope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isInvalidated;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Outline layerOutline;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean canUseCompositingLayer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private l6.u layoutDirection;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super x4.f, j0> drawBlock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private c parentLayer;

    /* JADX INFO: compiled from: GraphicsViewLayer.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"y4/s$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "outline", "Ll30/j0;", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Outline outline2;
            if (!(view instanceof s) || (outline2 = ((s) view).layerOutline) == null) {
                return;
            }
            outline.set(outline2);
        }
    }

    public s(View view, m1 m1Var, x4.a aVar) {
        super(view.getContext());
        this.ownerView = view;
        this.canvasHolder = m1Var;
        this.canvasDrawScope = aVar;
        setOutlineProvider(f89721m);
        this.canUseCompositingLayer = true;
        this.density = x4.e.a();
        this.layoutDirection = l6.u.Ltr;
        this.drawBlock = d.INSTANCE.a();
        setWillNotDraw(false);
        setClipBounds(null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsInvalidated() {
        return this.isInvalidated;
    }

    public final boolean c(Outline outline) {
        this.layerOutline = outline;
        return m.f89712a.a(this);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m1 m1Var = this.canvasHolder;
        Canvas canvasA = m1Var.getAndroidCanvas().getInternalCanvas();
        m1Var.getAndroidCanvas().b(canvas);
        e0 e0VarA = m1Var.getAndroidCanvas();
        x4.a aVar = this.canvasDrawScope;
        l6.e eVar = this.density;
        l6.u uVar = this.layoutDirection;
        float width = getWidth();
        long jD = u4.k.d((((long) Float.floatToRawIntBits(getHeight())) & 4294967295L) | (Float.floatToRawIntBits(width) << 32));
        c cVar = this.parentLayer;
        z30.l<? super x4.f, j0> lVar = this.drawBlock;
        l6.e density = aVar.getDrawContext().getDensity();
        l6.u layoutDirection = aVar.getDrawContext().getLayoutDirection();
        l1 l1VarE = aVar.getDrawContext().e();
        long jA = aVar.getDrawContext().a();
        c cVarH = aVar.getDrawContext().getGraphicsLayer();
        x4.d dVarQ1 = aVar.getDrawContext();
        dVarQ1.b(eVar);
        dVarQ1.c(uVar);
        dVarQ1.i(e0VarA);
        dVarQ1.g(jD);
        dVarQ1.f(cVar);
        e0VarA.q();
        try {
            lVar.invoke(aVar);
            e0VarA.n();
            x4.d dVarQ12 = aVar.getDrawContext();
            dVarQ12.b(density);
            dVarQ12.c(layoutDirection);
            dVarQ12.i(l1VarE);
            dVarQ12.g(jA);
            dVarQ12.f(cVarH);
            m1Var.getAndroidCanvas().b(canvasA);
            this.isInvalidated = false;
        } catch (Throwable th2) {
            e0VarA.n();
            x4.d dVarQ13 = aVar.getDrawContext();
            dVarQ13.b(density);
            dVarQ13.c(layoutDirection);
            dVarQ13.i(l1VarE);
            dVarQ13.g(jA);
            dVarQ13.f(cVarH);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: getCanUseCompositingLayer$ui_graphics, reason: from getter */
    public final boolean getCanUseCompositingLayer() {
        return this.canUseCompositingLayer;
    }

    public final m1 getCanvasHolder() {
        return this.canvasHolder;
    }

    public final View getOwnerView() {
        return this.ownerView;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.canUseCompositingLayer;
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        this.isInvalidated = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z11) {
        if (this.canUseCompositingLayer != z11) {
            this.canUseCompositingLayer = z11;
            invalidate();
        }
    }

    public final void setDrawParams(l6.e density, l6.u layoutDirection, c parentLayer, z30.l<? super x4.f, j0> drawBlock) {
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.drawBlock = drawBlock;
        this.parentLayer = parentLayer;
    }

    public final void setInvalidated(boolean z11) {
        this.isInvalidated = z11;
    }

    @Override // android.view.View
    public void forceLayout() {
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
    }
}
