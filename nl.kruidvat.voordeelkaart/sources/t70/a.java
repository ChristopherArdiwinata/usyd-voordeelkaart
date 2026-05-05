package t70;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import g40.d;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.r0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.v;
import l30.a0;
import l30.b0;
import l30.c0;
import l30.d0;
import l30.e0;
import l30.f0;
import l30.h0;
import l30.i0;
import l30.j0;
import l30.y;
import s70.b;
import w70.a1;
import w70.a3;
import w70.d3;
import w70.e3;
import w70.f;
import w70.f1;
import w70.g1;
import w70.g3;
import w70.h;
import w70.h3;
import w70.i1;
import w70.j3;
import w70.k;
import w70.k0;
import w70.k3;
import w70.l;
import w70.m3;
import w70.n3;
import w70.o2;
import w70.o3;
import w70.p3;
import w70.q;
import w70.q1;
import w70.r;
import w70.r1;
import w70.s0;
import w70.t2;
import w70.u0;
import w70.u2;
import w70.v0;
import w70.v2;
import w70.w1;
import y60.b;
import y60.i;
import z60.b;

/* JADX INFO: compiled from: BuiltinSerializers.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ú\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010&\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u001aG\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aG\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b\t\u0010\u0007\u001aa\u0010\u0011\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00100\u0002\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b\"\u0004\b\u0002\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0002*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0002*\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0002¢\u0006\u0004\b\u001f\u0010\u0019\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H\u0007¢\u0006\u0004\b!\u0010\u0019\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020#0\u0002*\u00020\"¢\u0006\u0004\b\u000b\u0010$\u001a\u0013\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0002¢\u0006\u0004\b&\u0010\u0019\u001a\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0002H\u0007¢\u0006\u0004\b(\u0010\u0019\u001a\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u0002*\u00020)¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u0002¢\u0006\u0004\b.\u0010\u0019\u001a\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u0002H\u0007¢\u0006\u0004\b0\u0010\u0019\u001a\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u0002020\u0002*\u000201¢\u0006\u0004\b\n\u00103\u001a\u0013\u00105\u001a\b\u0012\u0004\u0012\u0002040\u0002¢\u0006\u0004\b5\u0010\u0019\u001a\u0015\u00107\u001a\b\u0012\u0004\u0012\u0002060\u0002H\u0007¢\u0006\u0004\b7\u0010\u0019\u001a\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002090\u0002*\u000208¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0002¢\u0006\u0004\b=\u0010\u0019\u001a\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u0002*\u00020>¢\u0006\u0004\b@\u0010A\u001a\u0013\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u0002¢\u0006\u0004\bC\u0010\u0019\u001a\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u0002*\u00020D¢\u0006\u0004\bF\u0010G\u001a\u0013\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u0002¢\u0006\u0004\bI\u0010\u0019\u001a\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020J0\u0002*\u00020J¢\u0006\u0004\bK\u0010L\u001a\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020N0\u0002*\u00020M¢\u0006\u0004\b\f\u0010O\u001aM\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010V0\u0002\"\b\b\u0000\u0010Q*\u00020P\"\n\b\u0001\u0010R*\u0004\u0018\u00018\u00002\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000S2\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0007¢\u0006\u0004\bW\u0010X\u001a-\u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000Y0\u0002\"\u0004\b\u0000\u0010Q2\f\u0010U\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\bZ\u0010[\u001aG\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\\0\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002¢\u0006\u0004\b]\u0010\u0007\u001a\u0017\u0010R\u001a\b\u0012\u0004\u0012\u00020_0\u0002*\u00020^¢\u0006\u0004\bR\u0010`\u001a\u0017\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\u0002*\u00020a¢\u0006\u0004\bc\u0010d\u001a\u0017\u0010g\u001a\b\u0012\u0004\u0012\u00020f0\u0002*\u00020e¢\u0006\u0004\bg\u0010h\u001a\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020j0\u0002*\u00020i¢\u0006\u0004\bk\u0010l\u001a\u0017\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\u0002*\u00020m¢\u0006\u0004\bo\u0010p\u001a\u0019\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\u0002*\u00020qH\u0007¢\u0006\u0004\bs\u0010t\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020v0\u0002*\u00020uH\u0007¢\u0006\u0004\b\u0000\u0010w\u001a\u0015\u0010y\u001a\b\u0012\u0004\u0012\u00020x0\u0002H\u0007¢\u0006\u0004\by\u0010\u0019\"3\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002\"\b\b\u0000\u0010Q*\u00020P*\b\u0012\u0004\u0012\u00028\u00000\u00028F¢\u0006\f\u0012\u0004\b{\u0010|\u001a\u0004\bz\u0010[¨\u0006~"}, d2 = {"K", "V", "Ls70/b;", "keySerializer", "valueSerializer", "Ll30/s;", "m", "(Ls70/b;Ls70/b;)Ls70/b;", "", "j", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "Ll30/y;", "o", "(Ls70/b;Ls70/b;Ls70/b;)Ls70/b;", "Lkotlin/Char$Companion;", "", "w", "(Lkotlin/jvm/internal/g;)Ls70/b;", "", "d", "()Ls70/b;", "Lkotlin/Byte$Companion;", "", "v", "(Lkotlin/jvm/internal/e;)Ls70/b;", "", "c", "Ll30/b0;", "p", "Lkotlin/Short$Companion;", "", "(Lkotlin/jvm/internal/r0;)Ls70/b;", "", "n", "Ll30/i0;", "s", "Lkotlin/Int$Companion;", "", "z", "(Lkotlin/jvm/internal/r;)Ls70/b;", "", "g", "Ll30/d0;", "q", "Lkotlin/Long$Companion;", "", "(Lkotlin/jvm/internal/v;)Ls70/b;", "", "i", "Ll30/f0;", "r", "Lkotlin/Float$Companion;", "", "y", "(Lkotlin/jvm/internal/l;)Ls70/b;", "", "f", "Lkotlin/Double$Companion;", "", "x", "(Lkotlin/jvm/internal/k;)Ls70/b;", "", "e", "Lkotlin/Boolean$Companion;", "", "u", "(Lkotlin/jvm/internal/d;)Ls70/b;", "", "b", "Ll30/j0;", i.f21753n, "(Ll30/j0;)Ls70/b;", "Lkotlin/String$Companion;", "", "(Lkotlin/jvm/internal/t0;)Ls70/b;", "", "T", "E", "Lg40/d;", "kClass", "elementSerializer", "", "a", "(Lg40/d;Ls70/b;)Ls70/b;", "", "h", "(Ls70/b;)Ls70/b;", "", "k", "Ll30/c0$a;", "Ll30/c0;", "(Ll30/c0$a;)Ls70/b;", "Ll30/e0$a;", "Ll30/e0;", "F", "(Ll30/e0$a;)Ls70/b;", "Ll30/a0$a;", "Ll30/a0;", m20.a.f49006c, "(Ll30/a0$a;)Ls70/b;", "Ll30/h0$a;", "Ll30/h0;", "G", "(Ll30/h0$a;)Ls70/b;", "Ly60/b$a;", "Ly60/b;", "I", "(Ly60/b$a;)Ls70/b;", "Ly60/i$a;", "Ly60/i;", "J", "(Ly60/i$a;)Ls70/b;", "Lz60/b$a;", "Lz60/b;", "(Lz60/b$a;)Ls70/b;", "", "l", "t", "getNullable$annotations", "(Ls70/b;)V", "nullable", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {
    public static final b<Long> A(v vVar) {
        s.i(vVar, "<this>");
        return g1.f83314a;
    }

    public static final b<Short> B(r0 r0Var) {
        s.i(r0Var, "<this>");
        return u2.f83413a;
    }

    public static final b<String> C(t0 t0Var) {
        s.i(t0Var, "<this>");
        return v2.f83420a;
    }

    public static final b<a0> D(a0.Companion companion) {
        s.i(companion, "<this>");
        return e3.f83290a;
    }

    public static final b<c0> E(c0.Companion companion) {
        s.i(companion, "<this>");
        return h3.f83324a;
    }

    public static final b<e0> F(e0.Companion companion) {
        s.i(companion, "<this>");
        return k3.f83350a;
    }

    public static final b<h0> G(h0.Companion companion) {
        s.i(companion, "<this>");
        return n3.f83364a;
    }

    public static final b<j0> H(j0 j0Var) {
        s.i(j0Var, "<this>");
        return o3.f83371b;
    }

    public static final b<y60.b> I(b.Companion companion) {
        s.i(companion, "<this>");
        return w70.c0.f83268a;
    }

    public static final s70.b<y60.i> J(i.Companion companion) {
        s.i(companion, "<this>");
        return s0.f83397a;
    }

    public static final s70.b<z60.b> K(b.Companion companion) {
        s.i(companion, "<this>");
        return p3.f83382a;
    }

    public static final <T, E extends T> s70.b<E[]> a(d<T> kClass, s70.b<E> elementSerializer) {
        s.i(kClass, "kClass");
        s.i(elementSerializer, "elementSerializer");
        return new o2(kClass, elementSerializer);
    }

    public static final s70.b<boolean[]> b() {
        return h.f83318c;
    }

    public static final s70.b<byte[]> c() {
        return k.f83344c;
    }

    public static final s70.b<char[]> d() {
        return q.f83384c;
    }

    public static final s70.b<double[]> e() {
        return w70.a0.f83258c;
    }

    public static final s70.b<float[]> f() {
        return w70.j0.f83338c;
    }

    public static final s70.b<int[]> g() {
        return u0.f83409c;
    }

    public static final <T> s70.b<List<T>> h(s70.b<T> elementSerializer) {
        s.i(elementSerializer, "elementSerializer");
        return new f(elementSerializer);
    }

    public static final s70.b<long[]> i() {
        return f1.f83295c;
    }

    public static final <K, V> s70.b<Map.Entry<K, V>> j(s70.b<K> keySerializer, s70.b<V> valueSerializer) {
        s.i(keySerializer, "keySerializer");
        s.i(valueSerializer, "valueSerializer");
        return new i1(keySerializer, valueSerializer);
    }

    public static final <K, V> s70.b<Map<K, V>> k(s70.b<K> keySerializer, s70.b<V> valueSerializer) {
        s.i(keySerializer, "keySerializer");
        s.i(valueSerializer, "valueSerializer");
        return new a1(keySerializer, valueSerializer);
    }

    public static final s70.b l() {
        return q1.f83386a;
    }

    public static final <K, V> s70.b<l30.s<K, V>> m(s70.b<K> keySerializer, s70.b<V> valueSerializer) {
        s.i(keySerializer, "keySerializer");
        s.i(valueSerializer, "valueSerializer");
        return new w1(keySerializer, valueSerializer);
    }

    public static final s70.b<short[]> n() {
        return t2.f83408c;
    }

    public static final <A, B, C> s70.b<y<A, B, C>> o(s70.b<A> aSerializer, s70.b<B> bSerializer, s70.b<C> cSerializer) {
        s.i(aSerializer, "aSerializer");
        s.i(bSerializer, "bSerializer");
        s.i(cSerializer, "cSerializer");
        return new a3(aSerializer, bSerializer, cSerializer);
    }

    public static final s70.b<b0> p() {
        return d3.f83283c;
    }

    public static final s70.b<d0> q() {
        return g3.f83317c;
    }

    public static final s70.b<f0> r() {
        return j3.f83343c;
    }

    public static final s70.b<i0> s() {
        return m3.f83361c;
    }

    public static final <T> s70.b<T> t(s70.b<T> bVar) {
        s.i(bVar, "<this>");
        return bVar.getDescriptor().b() ? bVar : new r1(bVar);
    }

    public static final s70.b<Boolean> u(kotlin.jvm.internal.d dVar) {
        s.i(dVar, "<this>");
        return w70.i.f83326a;
    }

    public static final s70.b<Byte> v(e eVar) {
        s.i(eVar, "<this>");
        return l.f83352a;
    }

    public static final s70.b<Character> w(g gVar) {
        s.i(gVar, "<this>");
        return r.f83388a;
    }

    public static final s70.b<Double> x(kotlin.jvm.internal.k kVar) {
        s.i(kVar, "<this>");
        return w70.b0.f83265a;
    }

    public static final s70.b<Float> y(kotlin.jvm.internal.l lVar) {
        s.i(lVar, "<this>");
        return k0.f83345a;
    }

    public static final s70.b<Integer> z(kotlin.jvm.internal.r rVar) {
        s.i(rVar, "<this>");
        return v0.f83416a;
    }
}
