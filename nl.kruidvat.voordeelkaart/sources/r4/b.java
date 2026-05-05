package r4;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.u;
import v4.f0;
import v4.l1;
import x4.a;
import z30.l;

/* JADX INFO: compiled from: ComposeDragShadowBuilder.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lr4/b;", "Landroid/view/View$DragShadowBuilder;", "Ll6/e;", "density", "Lu4/k;", "decorationSize", "Lkotlin/Function1;", "Lx4/f;", "Ll30/j0;", "drawDragDecoration", "<init>", "(Ll6/e;JLz30/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/Point;", "outShadowSize", "outShadowTouchPoint", "onProvideShadowMetrics", "(Landroid/graphics/Point;Landroid/graphics/Point;)V", "Landroid/graphics/Canvas;", "canvas", "onDrawShadow", "(Landroid/graphics/Canvas;)V", "a", "Ll6/e;", "b", "J", "c", "Lz30/l;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l6.e density;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long decorationSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final l<x4.f, j0> drawDragDecoration;

    public /* synthetic */ b(l6.e eVar, long j11, l lVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j11, lVar);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        x4.a aVar = new x4.a();
        l6.e eVar = this.density;
        long j11 = this.decorationSize;
        u uVar = u.Ltr;
        l1 l1VarB = f0.b(canvas);
        l<x4.f, j0> lVar = this.drawDragDecoration;
        a.DrawParams drawParams = aVar.getDrawParams();
        l6.e density = drawParams.getDensity();
        u layoutDirection = drawParams.getLayoutDirection();
        l1 canvas2 = drawParams.getCanvas();
        long size = drawParams.getSize();
        a.DrawParams drawParams2 = aVar.getDrawParams();
        drawParams2.j(eVar);
        drawParams2.k(uVar);
        drawParams2.i(l1VarB);
        drawParams2.l(j11);
        l1VarB.q();
        lVar.invoke(aVar);
        l1VarB.n();
        a.DrawParams drawParams3 = aVar.getDrawParams();
        drawParams3.j(density);
        drawParams3.k(layoutDirection);
        drawParams3.i(canvas2);
        drawParams3.l(size);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point outShadowSize, Point outShadowTouchPoint) {
        l6.e eVar = this.density;
        outShadowSize.set(eVar.O0(eVar.J1(Float.intBitsToFloat((int) (this.decorationSize >> 32)))), eVar.O0(eVar.J1(Float.intBitsToFloat((int) (this.decorationSize & 4294967295L)))));
        outShadowTouchPoint.set(outShadowSize.x / 2, outShadowSize.y / 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private b(l6.e eVar, long j11, l<? super x4.f, j0> lVar) {
        this.density = eVar;
        this.decorationSize = j11;
        this.drawDragDecoration = lVar;
    }
}
