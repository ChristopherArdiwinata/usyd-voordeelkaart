package v4;

import androidx.compose.runtime.snapshots.g;
import com.adyen.threeds2.R;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: renamed from: v4.i1, reason: from toString */
/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0006*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\tR\u001a\u0010$\u001a\u00020\u001f8\u0016X\u0096D¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#¨\u0006'"}, d2 = {"Lv4/i1;", "Ln5/e0;", "Ln5/a2;", "Lo4/m$c;", "Lkotlin/Function1;", "Lv4/d3;", "Ll30/j0;", "layerBlock", "<init>", "(Lz30/l;)V", "a3", "()V", "Ll5/x0;", "Ll5/u0;", "measurable", "Ll6/c;", "constraints", "Ll5/w0;", "d", "(Ll5/x0;Ll5/u0;J)Ll5/w0;", "", "toString", "()Ljava/lang/String;", "Lu5/i0;", "s2", "(Lu5/i0;)V", "p", "Lz30/l;", "Z2", "()Lz30/l;", "b3", "", "q", "Z", "Q", "()Z", "isImportantForBounds", "D2", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class BlockGraphicsLayerModifier extends m.c implements n5.e0, n5.a2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private z30.l<? super d3, l30.j0> block;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean isImportantForBounds;

    /* JADX INFO: renamed from: v4.i1$a */
    /* JADX INFO: compiled from: GraphicsLayerModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll5/s1$a;", "Ll30/j0;", "a", "(Ll5/s1$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<AbstractC2444s1.a, l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC2444s1 f79908b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ BlockGraphicsLayerModifier f79909c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC2444s1 abstractC2444s1, BlockGraphicsLayerModifier blockGraphicsLayerModifier) {
            super(1);
            this.f79908b = abstractC2444s1;
            this.f79909c = blockGraphicsLayerModifier;
        }

        public final void a(AbstractC2444s1.a aVar) {
            AbstractC2444s1.a.d0(aVar, this.f79908b, 0, 0, 0.0f, this.f79909c.Z2(), 4, null);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(AbstractC2444s1.a aVar) {
            a(aVar);
            return l30.j0.f45804a;
        }
    }

    public BlockGraphicsLayerModifier(z30.l<? super d3, l30.j0> lVar) {
        this.block = lVar;
    }

    @Override // o4.m.c
    /* JADX INFO: renamed from: D2 */
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // n5.a2
    /* JADX INFO: renamed from: Q, reason: from getter */
    public boolean getIsImportantForBounds() {
        return this.isImportantForBounds;
    }

    public final z30.l<d3, l30.j0> Z2() {
        return this.block;
    }

    public final void a3() {
        n5.h0.e(this, this.block);
    }

    public final void b3(z30.l<? super d3, l30.j0> lVar) {
        this.block = lVar;
    }

    @Override // n5.e0
    public InterfaceC2458w0 d(InterfaceC2461x0 interfaceC2461x0, InterfaceC2451u0 interfaceC2451u0, long j11) {
        AbstractC2444s1 abstractC2444s1N0 = interfaceC2451u0.n0(j11);
        return InterfaceC2461x0.U1(interfaceC2461x0, abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC2444s1N0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC2444s1N0, this), 4, null);
    }

    @Override // n5.a2
    public void s2(u5.i0 i0Var) {
        boolean lastClip;
        e4 shape;
        if (o4.i.isGraphicsLayerShapeSemanticsEnabled) {
            n5.f1 f1VarL = n5.k.l(this, n5.h1.a(2));
            if (f1VarL.getWasLayerBlockInvoked()) {
                e4 lastShape = f1VarL.getLastShape();
                lastClip = f1VarL.getLastClip();
                shape = lastShape;
            } else {
                if (c3.f79868a == null) {
                    c3.f79868a = new z3();
                } else {
                    z3 z3Var = c3.f79868a;
                    kotlin.jvm.internal.s.f(z3Var);
                    z3Var.Q();
                }
                z3 z3Var2 = c3.f79868a;
                kotlin.jvm.internal.s.f(z3Var2);
                z3Var2.S(f1VarL.getLayoutNode().getDensity());
                z3Var2.U(l6.t.e(f1VarL.b()));
                g.Companion companion = androidx.compose.runtime.snapshots.g.INSTANCE;
                androidx.compose.runtime.snapshots.g gVarD = companion.d();
                z30.l<Object, l30.j0> lVarG = gVarD != null ? gVarD.g() : null;
                androidx.compose.runtime.snapshots.g gVarE = companion.e(gVarD);
                try {
                    this.block.invoke(z3Var2);
                    l30.j0 j0Var = l30.j0.f45804a;
                    companion.l(gVarD, gVarE, lVarG);
                    shape = z3Var2.getShape();
                    lastClip = z3Var2.getClip();
                } catch (Throwable th2) {
                    companion.l(gVarD, gVarE, lVarG);
                    throw th2;
                }
            }
            if (lastClip) {
                u5.g0.t0(i0Var, shape);
            }
        }
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.block + ')';
    }
}
