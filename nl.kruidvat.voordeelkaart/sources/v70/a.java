package v70;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: AbstractDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.*\u0004\u0018\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\n\b\u0002\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u00122\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00152\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020!2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020\u00052\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bP\u0010O¨\u0006Q"}, d2 = {"Lv70/a;", "Lv70/e;", "Lv70/c;", "<init>", "()V", "", "K", "()Ljava/lang/Object;", "", "E", "()Z", "", "h", "()Ljava/lang/Void;", "v", "", "G", "()B", "", "r", "()S", "", "f", "()I", "", "i", "()J", "", "s", "()F", "", "t", "()D", "", "w", "()C", "", "A", "()Ljava/lang/String;", "Lu70/f;", "enumDescriptor", "m", "(Lu70/f;)I", "descriptor", m20.a.f49006c, "(Lu70/f;)Lv70/e;", "T", "Ls70/a;", "deserializer", "previousValue", "J", "(Ls70/a;Ljava/lang/Object;)Ljava/lang/Object;", "d", "(Lu70/f;)Lv70/c;", "Ll30/j0;", "a", "(Lu70/f;)V", "index", "q", "(Lu70/f;I)Z", "x", "(Lu70/f;I)B", "j", "(Lu70/f;I)S", "z", "(Lu70/f;I)I", i.f21753n, "(Lu70/f;I)J", "F", "(Lu70/f;I)F", "p", "(Lu70/f;I)D", "o", "(Lu70/f;I)C", "g", "(Lu70/f;I)Ljava/lang/String;", "y", "(Lu70/f;I)Lv70/e;", "l", "(Lu70/f;ILs70/a;Ljava/lang/Object;)Ljava/lang/Object;", "n", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a implements e, c {
    @Override // v70.e
    public String A() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.String");
        return (String) objK;
    }

    @Override // v70.e
    public e D(u70.f descriptor) {
        s.i(descriptor, "descriptor");
        return this;
    }

    @Override // v70.e
    public boolean E() {
        return true;
    }

    @Override // v70.c
    public final float F(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return s();
    }

    @Override // v70.e
    public byte G() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objK).byteValue();
    }

    @Override // v70.c
    public final long H(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return i();
    }

    @Override // v70.c
    public /* bridge */ int I(u70.f fVar) {
        return super.I(fVar);
    }

    public <T> T J(s70.a<? extends T> deserializer, T previousValue) {
        s.i(deserializer, "deserializer");
        return (T) u(deserializer);
    }

    public Object K() {
        throw new SerializationException(o0.c(getClass()) + " can't retrieve untyped values");
    }

    @Override // v70.c
    public void a(u70.f descriptor) {
        s.i(descriptor, "descriptor");
    }

    @Override // v70.e
    public c d(u70.f descriptor) {
        s.i(descriptor, "descriptor");
        return this;
    }

    @Override // v70.e
    public int f() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objK).intValue();
    }

    @Override // v70.c
    public final String g(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return A();
    }

    @Override // v70.e
    public Void h() {
        return null;
    }

    @Override // v70.e
    public long i() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objK).longValue();
    }

    @Override // v70.c
    public final short j(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return r();
    }

    @Override // v70.c
    public /* bridge */ boolean k() {
        return super.k();
    }

    @Override // v70.c
    public <T> T l(u70.f descriptor, int index, s70.a<? extends T> deserializer, T previousValue) {
        s.i(descriptor, "descriptor");
        s.i(deserializer, "deserializer");
        return (T) J(deserializer, previousValue);
    }

    @Override // v70.e
    public int m(u70.f enumDescriptor) {
        s.i(enumDescriptor, "enumDescriptor");
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objK).intValue();
    }

    @Override // v70.c
    public final <T> T n(u70.f descriptor, int index, s70.a<? extends T> deserializer, T previousValue) {
        s.i(descriptor, "descriptor");
        s.i(deserializer, "deserializer");
        return (deserializer.getDescriptor().b() || E()) ? (T) J(deserializer, previousValue) : (T) h();
    }

    @Override // v70.c
    public final char o(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return w();
    }

    @Override // v70.c
    public final double p(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return t();
    }

    @Override // v70.c
    public final boolean q(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return v();
    }

    @Override // v70.e
    public short r() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objK).shortValue();
    }

    @Override // v70.e
    public float s() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objK).floatValue();
    }

    @Override // v70.e
    public double t() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objK).doubleValue();
    }

    @Override // v70.e
    public /* bridge */ <T> T u(s70.a<? extends T> aVar) {
        return (T) super.u(aVar);
    }

    @Override // v70.e
    public boolean v() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objK).booleanValue();
    }

    @Override // v70.e
    public char w() {
        Object objK = K();
        s.g(objK, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objK).charValue();
    }

    @Override // v70.c
    public final byte x(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return G();
    }

    @Override // v70.c
    public e y(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return D(descriptor.g(index));
    }

    @Override // v70.c
    public final int z(u70.f descriptor, int index) {
        s.i(descriptor, "descriptor");
        return f();
    }
}
