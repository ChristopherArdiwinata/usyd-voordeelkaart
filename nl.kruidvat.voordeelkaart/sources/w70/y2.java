package w70;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: Tagged.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00028\u0000*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010,\u001a\u00020\rH\u0014¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J3\u00105\u001a\u00028\u0001\"\n\b\u0001\u0010!*\u0004\u0018\u00010\u00012\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00032\u0006\u00107\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0015¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0018¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u000e¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u001d¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020 ¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020#¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020&¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020)¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\r¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u00122\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bQ\u0010RJ\u001d\u0010S\u001a\u00020\u00152\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bS\u0010TJ\u001d\u0010U\u001a\u00020\u00182\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bU\u0010VJ\u001d\u0010W\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bW\u0010XJ\u001d\u0010Y\u001a\u00020\u001d2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bY\u0010ZJ\u001d\u0010[\u001a\u00020 2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b[\u0010\\J\u001d\u0010]\u001a\u00020#2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b]\u0010^J\u001d\u0010_\u001a\u00020&2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b_\u0010`J\u001d\u0010a\u001a\u00020)2\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020\u00032\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bc\u0010dJA\u0010e\u001a\u00028\u0001\"\n\b\u0001\u0010!*\u0004\u0018\u00010\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u00103\u001a\b\u0012\u0004\u0012\u00028\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\be\u0010fJC\u0010g\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010!*\u00020\u00012\u0006\u00107\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001022\b\u00104\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bg\u0010fJ\u0017\u0010j\u001a\u00020i2\u0006\u0010h\u001a\u00028\u0000H\u0004¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00028\u0000H\u0005¢\u0006\u0004\bl\u0010mR*\u0010t\u001a\u0012\u0012\u0004\u0012\u00028\u00000nj\b\u0012\u0004\u0012\u00028\u0000`o8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0016\u0010w\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010x\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bv\u0010m¨\u0006y"}, d2 = {"Lw70/y2;", "", "Tag", "Lv70/e;", "Lv70/c;", "<init>", "()V", "E", "tag", "Lkotlin/Function0;", "block", "e0", "(Ljava/lang/Object;Lz30/a;)Ljava/lang/Object;", "Lu70/f;", "", "index", "a0", "(Lu70/f;I)Ljava/lang/Object;", "", "O", "(Ljava/lang/Object;)Z", "", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Ljava/lang/Object;)B", "", "X", "(Ljava/lang/Object;)S", "V", "(Ljava/lang/Object;)I", "", "W", "(Ljava/lang/Object;)J", "", "T", "(Ljava/lang/Object;)F", "", "R", "(Ljava/lang/Object;)D", "", "Q", "(Ljava/lang/Object;)C", "", "Y", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", m20.a.f49005b, "(Ljava/lang/Object;Lu70/f;)I", "inlineDescriptor", "U", "(Ljava/lang/Object;Lu70/f;)Lv70/e;", "Ls70/a;", "deserializer", "previousValue", "N", "(Ls70/a;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", m20.a.f49006c, "(Lu70/f;)Lv70/e;", "", "h", "()Ljava/lang/Void;", "v", "()Z", "G", "()B", "r", "()S", "f", "()I", "i", "()J", "s", "()F", "t", "()D", "w", "()C", "A", "()Ljava/lang/String;", "m", "(Lu70/f;)I", "q", "(Lu70/f;I)Z", "x", "(Lu70/f;I)B", "j", "(Lu70/f;I)S", "z", "(Lu70/f;I)I", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lu70/f;I)J", "F", "(Lu70/f;I)F", "p", "(Lu70/f;I)D", "o", "(Lu70/f;I)C", "g", "(Lu70/f;I)Ljava/lang/String;", "y", "(Lu70/f;I)Lv70/e;", "l", "(Lu70/f;ILs70/a;Ljava/lang/Object;)Ljava/lang/Object;", "n", "name", "Ll30/j0;", "d0", "(Ljava/lang/Object;)V", "c0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "b0", "()Ljava/util/ArrayList;", "tagStack", "c", "Z", "flag", "currentTagOrNull", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class y2<Tag> implements v70.e, v70.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Tag> tagStack = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean flag;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object L(y2 y2Var, s70.a aVar, Object obj) {
        return (aVar.getDescriptor().b() || y2Var.E()) ? y2Var.N(aVar, obj) : y2Var.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object M(y2 y2Var, s70.a aVar, Object obj) {
        return y2Var.N(aVar, obj);
    }

    private final <E> E e0(Tag tag, z30.a<? extends E> block) {
        d0(tag);
        E eInvoke = block.invoke();
        if (!this.flag) {
            c0();
        }
        this.flag = false;
        return eInvoke;
    }

    @Override // v70.e
    public final String A() {
        return Y(c0());
    }

    @Override // v70.e
    public v70.e D(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return U(c0(), descriptor);
    }

    @Override // v70.c
    public final float F(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return T(a0(descriptor, index));
    }

    @Override // v70.e
    public final byte G() {
        return P(c0());
    }

    @Override // v70.c
    public final long H(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return W(a0(descriptor, index));
    }

    @Override // v70.c
    public /* bridge */ int I(u70.f fVar) {
        return super.I(fVar);
    }

    protected <T> T N(s70.a<? extends T> deserializer, T previousValue) {
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) u(deserializer);
    }

    protected abstract boolean O(Tag tag);

    protected abstract byte P(Tag tag);

    protected abstract char Q(Tag tag);

    protected abstract double R(Tag tag);

    protected abstract int S(Tag tag, u70.f enumDescriptor);

    protected abstract float T(Tag tag);

    protected v70.e U(Tag tag, u70.f inlineDescriptor) {
        kotlin.jvm.internal.s.i(inlineDescriptor, "inlineDescriptor");
        d0(tag);
        return this;
    }

    protected abstract int V(Tag tag);

    protected abstract long W(Tag tag);

    protected abstract short X(Tag tag);

    protected abstract String Y(Tag tag);

    protected final Tag Z() {
        return (Tag) kotlin.collections.u.G0(this.tagStack);
    }

    protected abstract Tag a0(u70.f fVar, int i11);

    public final ArrayList<Tag> b0() {
        return this.tagStack;
    }

    protected final Tag c0() {
        ArrayList<Tag> arrayList = this.tagStack;
        Tag tagRemove = arrayList.remove(kotlin.collections.u.p(arrayList));
        this.flag = true;
        return tagRemove;
    }

    protected final void d0(Tag name) {
        this.tagStack.add(name);
    }

    @Override // v70.e
    public final int f() {
        return V(c0());
    }

    @Override // v70.c
    public final String g(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return Y(a0(descriptor, index));
    }

    @Override // v70.e
    public final Void h() {
        return null;
    }

    @Override // v70.e
    public final long i() {
        return W(c0());
    }

    @Override // v70.c
    public final short j(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return X(a0(descriptor, index));
    }

    @Override // v70.c
    public /* bridge */ boolean k() {
        return super.k();
    }

    @Override // v70.c
    public final <T> T l(u70.f descriptor, int index, final s70.a<? extends T> deserializer, final T previousValue) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) e0(a0(descriptor, index), new z30.a() { // from class: w70.w2
            @Override // z30.a
            public final Object invoke() {
                return y2.M(this.f83423a, deserializer, previousValue);
            }
        });
    }

    @Override // v70.e
    public final int m(u70.f enumDescriptor) {
        kotlin.jvm.internal.s.i(enumDescriptor, "enumDescriptor");
        return S(c0(), enumDescriptor);
    }

    @Override // v70.c
    public final <T> T n(u70.f descriptor, int index, final s70.a<? extends T> deserializer, final T previousValue) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        kotlin.jvm.internal.s.i(deserializer, "deserializer");
        return (T) e0(a0(descriptor, index), new z30.a() { // from class: w70.x2
            @Override // z30.a
            public final Object invoke() {
                return y2.L(this.f83430a, deserializer, previousValue);
            }
        });
    }

    @Override // v70.c
    public final char o(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return Q(a0(descriptor, index));
    }

    @Override // v70.c
    public final double p(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return R(a0(descriptor, index));
    }

    @Override // v70.c
    public final boolean q(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return O(a0(descriptor, index));
    }

    @Override // v70.e
    public final short r() {
        return X(c0());
    }

    @Override // v70.e
    public final float s() {
        return T(c0());
    }

    @Override // v70.e
    public final double t() {
        return R(c0());
    }

    @Override // v70.e
    public abstract /* bridge */ <T> T u(s70.a<? extends T> aVar);

    @Override // v70.e
    public final boolean v() {
        return O(c0());
    }

    @Override // v70.e
    public final char w() {
        return Q(c0());
    }

    @Override // v70.c
    public final byte x(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return P(a0(descriptor, index));
    }

    @Override // v70.c
    public final v70.e y(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return U(a0(descriptor, index), descriptor.g(index));
    }

    @Override // v70.c
    public final int z(u70.f descriptor, int index) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        return V(a0(descriptor, index));
    }
}
