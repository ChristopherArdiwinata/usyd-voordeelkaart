package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import java.util.List;
import k4.b;
import k4.v;
import k4.z;
import kotlin.C3835g3;
import kotlin.C3837g5;
import kotlin.C3941v4;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3827f2;
import kotlin.InterfaceC3834g2;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import u4.g;
import x5.z3;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R+\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R+\u0010,\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R+\u0010\t\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Lc3/r5;", "", "Lp2/y1;", "initialOrientation", "", "initial", "<init>", "(Lp2/y1;F)V", "()V", "orientation", "Lu4/g;", "cursorRect", "", "containerSize", "textFieldSize", "Ll30/j0;", "o", "(Lp2/y1;Lu4/g;II)V", "cursorStart", "cursorEnd", "f", "(FFI)V", "Lx5/z3;", "selection", "i", "(J)I", "<set-?>", "a", "Lz3/f2;", "h", "()F", "l", "(F)V", "offset", "b", "g", "k", "maximum", "c", "Lz3/g2;", "getViewportSize", "()I", "n", "(I)V", "viewportSize", "d", "Lu4/g;", "previousCursorRect", "e", "J", "getPreviousSelection-d9O1mEE", "()J", "m", "(J)V", "previousSelection", "Lz3/i2;", "j", "()Lp2/y1;", "setOrientation", "(Lp2/y1;)V", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final v<r5, Object> f11978h = b.b(new p() { // from class: c3.p5
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return r5.c((z) obj, (r5) obj2);
        }
    }, new l() { // from class: c3.q5
        @Override // z30.l
        public final Object invoke(Object obj) {
            return r5.d((List) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 offset;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3827f2 maximum;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3834g2 viewportSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private g previousCursorRect;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long previousSelection;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 orientation;

    /* JADX INFO: renamed from: c3.r5$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lc3/r5$a;", "", "<init>", "()V", "Lk4/v;", "Lc3/r5;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<r5, Object> a() {
            return r5.f11978h;
        }

        private Companion() {
        }
    }

    public r5(EnumC2622y1 enumC2622y1, float f11) {
        this.offset = C3835g3.a(f11);
        this.maximum = C3835g3.a(0.0f);
        this.viewportSize = C3941v4.a(0);
        this.previousCursorRect = g.INSTANCE.a();
        this.previousSelection = z3.INSTANCE.a();
        this.orientation = C3837g5.i(enumC2622y1, C3837g5.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(z zVar, r5 r5Var) {
        return u.q(Float.valueOf(r5Var.h()), Boolean.valueOf(r5Var.j() == EnumC2622y1.Vertical));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r5 d(List list) {
        Object obj = list.get(1);
        s.g(obj, "null cannot be cast to non-null type kotlin.Boolean");
        EnumC2622y1 enumC2622y1 = ((Boolean) obj).booleanValue() ? EnumC2622y1.Vertical : EnumC2622y1.Horizontal;
        Object obj2 = list.get(0);
        s.g(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new r5(enumC2622y1, ((Float) obj2).floatValue());
    }

    private final void k(float f11) {
        this.maximum.J(f11);
    }

    private final void n(int i11) {
        this.viewportSize.k(i11);
    }

    public final void f(float cursorStart, float cursorEnd, int containerSize) {
        float fH = h();
        float f11 = containerSize;
        float f12 = fH + f11;
        l(h() + ((cursorEnd <= f12 && (cursorStart >= fH || cursorEnd - cursorStart <= f11)) ? (cursorStart >= fH || cursorEnd - cursorStart > f11) ? 0.0f : cursorStart - fH : cursorEnd - f12));
    }

    public final float g() {
        return this.maximum.a();
    }

    public final float h() {
        return this.offset.a();
    }

    public final int i(long selection) {
        return z3.n(selection) != z3.n(this.previousSelection) ? z3.n(selection) : z3.i(selection) != z3.i(this.previousSelection) ? z3.i(selection) : z3.l(selection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EnumC2622y1 j() {
        return (EnumC2622y1) this.orientation.getValue();
    }

    public final void l(float f11) {
        this.offset.J(f11);
    }

    public final void m(long j11) {
        this.previousSelection = j11;
    }

    public final void o(EnumC2622y1 orientation, g cursorRect, int containerSize, int textFieldSize) {
        float f11 = textFieldSize - containerSize;
        k(f11);
        if (cursorRect.getLeft() != this.previousCursorRect.getLeft() || cursorRect.getTop() != this.previousCursorRect.getTop()) {
            boolean z11 = orientation == EnumC2622y1.Vertical;
            f(z11 ? cursorRect.getTop() : cursorRect.getLeft(), z11 ? cursorRect.getBottom() : cursorRect.getRight(), containerSize);
            this.previousCursorRect = cursorRect;
        }
        l(k.m(h(), 0.0f, f11));
        n(containerSize);
    }

    public /* synthetic */ r5(EnumC2622y1 enumC2622y1, float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2622y1, (i11 & 2) != 0 ? 0.0f : f11);
    }

    public r5() {
        this(EnumC2622y1.Vertical, 0.0f, 2, null);
    }
}
