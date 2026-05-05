package n3;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC3836g4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o3.Selection;
import o3.i0;
import o3.q1;
import v4.q3;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Ln3/m;", "Lz3/g4;", "", "selectableId", "Lo3/q1;", "selectionRegistrar", "Lv4/r1;", "backgroundSelectionColor", "Ln3/p;", "params", "<init>", "(JLo3/q1;JLn3/p;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ll30/j0;", "c", "()V", "h", "d", "Lx5/s3;", "textLayoutResult", "m", "(Lx5/s3;)V", "Ll5/a0;", "coordinates", "l", "(Ll5/a0;)V", "Lx4/f;", "drawScope", "f", "(Lx4/f;)V", "a", "J", "b", "Lo3/q1;", "Ln3/p;", "Lo3/i0;", "e", "Lo3/i0;", "selectable", "Lo4/m;", "Lo4/m;", "g", "()Lo4/m;", "modifier", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m implements InterfaceC3836g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long selectableId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final q1 selectionRegistrar;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long backgroundSelectionColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p params;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private i0 selectable;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final o4.m modifier;

    public /* synthetic */ m(long j11, q1 q1Var, long j12, p pVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, q1Var, j12, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 i(m mVar) {
        return mVar.params.getLayoutCoordinates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2371a0 j(m mVar) {
        return mVar.params.getLayoutCoordinates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextLayoutResult k(m mVar) {
        return mVar.params.getTextLayoutResult();
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        this.selectable = this.selectionRegistrar.d(new o3.u(this.selectableId, new z30.a() { // from class: n3.j
            @Override // z30.a
            public final Object invoke() {
                return m.j(this.f50966a);
            }
        }, new z30.a() { // from class: n3.k
            @Override // z30.a
            public final Object invoke() {
                return m.k(this.f50967a);
            }
        }));
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
        i0 i0Var = this.selectable;
        if (i0Var != null) {
            this.selectionRegistrar.b(i0Var);
            this.selectable = null;
        }
    }

    public final void f(x4.f drawScope) {
        Selection selectionB = this.selectionRegistrar.e().b(this.selectableId);
        if (selectionB == null) {
            return;
        }
        int offset = !selectionB.getHandlesCrossed() ? selectionB.getStart().getOffset() : selectionB.getEnd().getOffset();
        int offset2 = !selectionB.getHandlesCrossed() ? selectionB.getEnd().getOffset() : selectionB.getStart().getOffset();
        if (offset == offset2) {
            return;
        }
        i0 i0Var = this.selectable;
        int iA = i0Var != null ? i0Var.a() : 0;
        q3 q3VarE = this.params.e(f40.k.j(offset, iA), f40.k.j(offset2, iA));
        if (q3VarE == null) {
            return;
        }
        if (!this.params.f()) {
            x4.f.t2(drawScope, q3VarE, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.a() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.a() & 4294967295L));
        int iB = v4.q1.INSTANCE.b();
        x4.d drawContext = drawScope.getDrawContext();
        long jA = drawContext.a();
        drawContext.e().q();
        try {
            drawContext.getTransform().c(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, iB);
            x4.f.t2(drawScope, q3VarE, this.backgroundSelectionColor, 0.0f, null, null, 0, 60, null);
        } finally {
            drawContext.e().n();
            drawContext.g(jA);
        }
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final o4.m getModifier() {
        return this.modifier;
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        i0 i0Var = this.selectable;
        if (i0Var != null) {
            this.selectionRegistrar.b(i0Var);
            this.selectable = null;
        }
    }

    public final void l(InterfaceC2371a0 coordinates) {
        this.params = p.c(this.params, coordinates, null, 2, null);
        this.selectionRegistrar.f(this.selectableId);
    }

    public final void m(TextLayoutResult textLayoutResult) {
        TextLayoutResult textLayoutResult2 = this.params.getTextLayoutResult();
        if (textLayoutResult2 != null && !kotlin.jvm.internal.s.e(textLayoutResult2.getLayoutInput().getText(), textLayoutResult.getLayoutInput().getText())) {
            this.selectionRegistrar.g(this.selectableId);
        }
        this.params = p.c(this.params, null, textLayoutResult, 1, null);
    }

    private m(long j11, q1 q1Var, long j12, p pVar) {
        this.selectableId = j11;
        this.selectionRegistrar = q1Var;
        this.backgroundSelectionColor = j12;
        this.params = pVar;
        this.modifier = h5.v.b(o.a(q1Var, j11, new z30.a() { // from class: n3.l
            @Override // z30.a
            public final Object invoke() {
                return m.i(this.f50968a);
            }
        }), h5.u.INSTANCE.c(), false, 2, null);
    }

    public /* synthetic */ m(long j11, q1 q1Var, long j12, p pVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, q1Var, j12, (i11 & 8) != 0 ? p.INSTANCE.a() : pVar, null);
    }
}
