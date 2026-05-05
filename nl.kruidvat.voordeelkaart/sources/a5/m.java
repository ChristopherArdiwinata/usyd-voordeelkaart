package a5;

import com.adyen.threeds2.R;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import l30.j0;
import u4.k;
import v4.f3;
import v4.g3;
import v4.s1;

/* JADX INFO: compiled from: Vector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R/\u00106\u001a\u0004\u0018\u00010\f2\b\u0010/\u001a\u0004\u0018\u00010\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107R+\u0010>\u001a\u0002092\u0006\u0010/\u001a\u0002098@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u00101\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010A\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010BR\u0016\u0010D\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010BR \u0010G\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010FR\u0014\u0010J\u001a\u00020H8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010I¨\u0006K"}, d2 = {"La5/m;", "La5/l;", "La5/c;", "root", "<init>", "(La5/c;)V", "Ll30/j0;", "h", "()V", "Lx4/f;", "", "alpha", "Lv4/s1;", "colorFilter", "i", "(Lx4/f;FLv4/s1;)V", "a", "(Lx4/f;)V", "", "toString", "()Ljava/lang/String;", "b", "La5/c;", "l", "()La5/c;", "c", "Ljava/lang/String;", "getName", "p", "(Ljava/lang/String;)V", "name", "", "d", "Z", "isDirty", "La5/a;", "e", "La5/a;", "cacheDrawScope", "Lkotlin/Function0;", "f", "Lz30/a;", "getInvalidateCallback$ui", "()Lz30/a;", "o", "(Lz30/a;)V", "invalidateCallback", "<set-?>", "g", "Lz3/i2;", "k", "()Lv4/s1;", "n", "(Lv4/s1;)V", "intrinsicColorFilter", "Lv4/s1;", "tintFilter", "Lu4/k;", "m", "()J", "q", "(J)V", "viewportSize", "j", "J", "previousDrawSize", "F", "rootScaleX", "rootScaleY", "Lkotlin/Function1;", "Lz30/l;", "drawVectorBlock", "Lv4/g3;", "()I", "cacheBitmapConfig", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a5.c root;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String name;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean isDirty;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final a5.a cacheDrawScope;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private z30.a<j0> invalidateCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 intrinsicColorFilter;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private s1 tintFilter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 viewportSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private long previousDrawSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private float rootScaleX;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private float rootScaleY;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final z30.l<x4.f, j0> drawVectorBlock;

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"La5/l;", "it", "Ll30/j0;", "a", "(La5/l;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends u implements z30.l<l, j0> {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            m.this.h();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(l lVar) {
            a(lVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lx4/f;", "Ll30/j0;", "a", "(Lx4/f;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends u implements z30.l<x4.f, j0> {
        b() {
            super(1);
        }

        public final void a(x4.f fVar) {
            a5.c root = m.this.getRoot();
            m mVar = m.this;
            float f11 = mVar.rootScaleX;
            float f12 = mVar.rootScaleY;
            long jC = u4.e.INSTANCE.c();
            x4.d drawContext = fVar.getDrawContext();
            long jA = drawContext.a();
            drawContext.e().q();
            try {
                drawContext.getTransform().g(f11, f12, jC);
                root.a(fVar);
            } finally {
                drawContext.e().n();
                drawContext.g(jA);
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(x4.f fVar) {
            a(fVar);
            return j0.f45804a;
        }
    }

    public m(a5.c cVar) {
        super(null);
        this.root = cVar;
        cVar.d(new a());
        this.name = "";
        this.isDirty = true;
        this.cacheDrawScope = new a5.a();
        this.invalidateCallback = c.f814b;
        this.intrinsicColorFilter = C3886n5.e(null, null, 2, null);
        k.Companion companion = u4.k.INSTANCE;
        this.viewportSize = C3886n5.e(u4.k.c(companion.b()), null, 2, null);
        this.previousDrawSize = companion.a();
        this.rootScaleX = 1.0f;
        this.rootScaleY = 1.0f;
        this.drawVectorBlock = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.isDirty = true;
        this.invalidateCallback.invoke();
    }

    @Override // a5.l
    public void a(x4.f fVar) {
        i(fVar, 1.0f, null);
    }

    public final void i(x4.f fVar, float f11, s1 s1Var) {
        x4.f fVar2;
        int iA = (this.root.getIsTintable() && this.root.getTintColor() != 16 && o.f(k()) && o.f(s1Var)) ? g3.INSTANCE.a() : g3.INSTANCE.b();
        if (!this.isDirty && u4.k.f(this.previousDrawSize, fVar.a()) && g3.i(iA, j())) {
            fVar2 = fVar;
        } else {
            this.tintFilter = g3.i(iA, g3.INSTANCE.a()) ? s1.Companion.b(s1.INSTANCE, o.g(this.root.getTintColor()), 0, 2, null) : null;
            this.rootScaleX = Float.intBitsToFloat((int) (fVar.a() >> 32)) / Float.intBitsToFloat((int) (m() >> 32));
            this.rootScaleY = Float.intBitsToFloat((int) (fVar.a() & 4294967295L)) / Float.intBitsToFloat((int) (m() & 4294967295L));
            fVar2 = fVar;
            this.cacheDrawScope.b(iA, l6.s.c((((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.a() & 4294967295L))))) & 4294967295L) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (fVar.a() >> 32))))) << 32)), fVar2, fVar.getLayoutDirection(), this.drawVectorBlock);
            this.isDirty = false;
            this.previousDrawSize = fVar2.a();
        }
        if (s1Var == null) {
            s1Var = k() != null ? k() : this.tintFilter;
        }
        this.cacheDrawScope.c(fVar2, f11, s1Var);
    }

    public final int j() {
        f3 mCachedImage = this.cacheDrawScope.getMCachedImage();
        return mCachedImage != null ? mCachedImage.d() : g3.INSTANCE.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final s1 k() {
        return (s1) this.intrinsicColorFilter.getValue();
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final a5.c getRoot() {
        return this.root;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long m() {
        return ((u4.k) this.viewportSize.getValue()).getPackedValue();
    }

    public final void n(s1 s1Var) {
        this.intrinsicColorFilter.setValue(s1Var);
    }

    public final void o(z30.a<j0> aVar) {
        this.invalidateCallback = aVar;
    }

    public final void p(String str) {
        this.name = str;
    }

    public final void q(long j11) {
        this.viewportSize.setValue(u4.k.c(j11));
    }

    public String toString() {
        String str = "Params: \tname: " + this.name + "\n\tviewportWidth: " + Float.intBitsToFloat((int) (m() >> 32)) + "\n\tviewportHeight: " + Float.intBitsToFloat((int) (m() & 4294967295L)) + "\n";
        kotlin.jvm.internal.s.h(str, "toString(...)");
        return str;
    }

    /* JADX INFO: compiled from: Vector.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class c extends u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f814b = new c();

        c() {
            super(0);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }

        public final void a() {
        }
    }
}
