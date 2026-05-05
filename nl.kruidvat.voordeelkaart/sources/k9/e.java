package k9;

import android.os.Bundle;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC1830h;
import kotlin.AbstractC1895y1;
import kotlin.C1809b2;
import kotlin.Metadata;
import kotlin.collections.u;

/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\tR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0010\u0010\tR\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0015\u0010\tR\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0018\u0010\tR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0007\u001a\u0004\b\u001b\u0010\tR'\u0010\u001f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001d0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001e\u0010\tR'\u0010\"\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b!\u0010\tR\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0007\u001a\u0004\b\u0006\u0010\tR%\u0010&\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010 0\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006'"}, d2 = {"Lk9/e;", "", "<init>", "()V", "Le9/y1;", "", "b", "Le9/y1;", "g", "()Le9/y1;", "IntNullableType", "", "c", "a", "BoolNullableType", "", "d", "e", "DoubleType", "DoubleNullableType", "", "f", "FloatNullableType", "", "h", "LongNullableType", "", "i", "StringNonNullableType", "", "j", "StringNullableArrayType", "", "k", "StringNullableListType", "", "DoubleArrayType", "l", "DoubleListType", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f43444a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Integer> IntNullableType = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Boolean> BoolNullableType = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Double> DoubleType = new C0621e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Double> DoubleNullableType = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Float> FloatNullableType = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<Long> LongNullableType = new h();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<String> StringNonNullableType = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<String[]> StringNullableArrayType = new j();

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<List<String>> StringNullableListType = new k();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<double[]> DoubleArrayType = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final AbstractC1895y1<List<Double>> DoubleListType = new c();

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$a", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Boolean;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Boolean;", "l", "(Ljava/lang/String;)Ljava/lang/Boolean;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends AbstractC1895y1<Boolean> {
        a() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "boolean_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Boolean a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return Boolean.valueOf(ba.b.e(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        public Boolean l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
                return null;
            }
            return AbstractC1895y1.f25282n.l(value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Boolean value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            if (value == null) {
                ba.i.m(ba.i.a(bundle), key);
            } else {
                AbstractC1895y1.f25282n.h(bundle, key, value);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"k9/e$b", "Le9/h;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;[D)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)[D", "o", "(Ljava/lang/String;)[D", "previousValue", "p", "(Ljava/lang/String;[D)[D", "other", "", "s", "([D[D)Z", "", "r", "([D)Ljava/util/List;", "m", "()[D", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends AbstractC1830h<double[]> {
        b() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double[]";
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public double[] k() {
            return new double[0];
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public double[] a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return ba.b.i(bundleA, key);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public double[] l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return new double[]{e.f43444a.e().l(value).doubleValue()};
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public double[] g(String value, double[] previousValue) {
            double[] dArrE;
            kotlin.jvm.internal.s.i(value, "value");
            return (previousValue == null || (dArrE = kotlin.collections.n.E(previousValue, l(value))) == null) ? l(value) : dArrE;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, double[] value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.i.a(bundle);
            if (value == null) {
                ba.i.m(bundleA, key);
            } else {
                ba.i.f(bundleA, key, value);
            }
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<String> l(double[] value) {
            List<Double> listE1;
            if (value == null || (listE1 = kotlin.collections.n.e1(value)) == null) {
                return u.n();
            }
            ArrayList arrayList = new ArrayList(u.y(listE1, 10));
            Iterator<T> it = listE1.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
            }
            return arrayList;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean j(double[] value, double[] other) {
            return kotlin.collections.n.d(value != null ? kotlin.collections.n.S(value) : null, other != null ? kotlin.collections.n.S(other) : null);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00072\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0016\u001a\u00020\u00152\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"k9/e$c", "Le9/h;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "o", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "p", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "s", "(Ljava/util/List;Ljava/util/List;)Z", "r", "(Ljava/util/List;)Ljava/util/List;", "m", "()Ljava/util/List;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends AbstractC1830h<List<? extends Double>> {
        c() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<Double>";
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List<Double> k() {
            return u.n();
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List<Double> a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return kotlin.collections.n.e1(ba.b.i(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List<Double> l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return u.e(e.f43444a.e().l(value));
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List<Double> g(String value, List<Double> previousValue) {
            List<Double> listP0;
            kotlin.jvm.internal.s.i(value, "value");
            return (previousValue == null || (listP0 = u.P0(previousValue, l(value))) == null) ? l(value) : listP0;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, List<Double> value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.i.a(bundle);
            if (value == null) {
                ba.i.m(bundleA, key);
            } else {
                ba.i.f(bundleA, key, u.g1(value));
            }
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<String> l(List<Double> value) {
            if (value == null) {
                return u.n();
            }
            ArrayList arrayList = new ArrayList(u.y(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
            }
            return arrayList;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean j(List<Double> value, List<Double> other) {
            return kotlin.collections.n.d(value != null ? (Double[]) value.toArray(new Double[0]) : null, other != null ? (Double[]) other.toArray(new Double[0]) : null);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$d", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Double;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Double;", "l", "(Ljava/lang/String;)Ljava/lang/Double;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends AbstractC1895y1<Double> {
        d() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Double a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return Double.valueOf(ba.b.h(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        public Double l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
                return null;
            }
            return e.f43444a.e().l(value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Double value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            if (value == null) {
                ba.i.m(ba.i.a(bundle), key);
            } else {
                e.f43444a.e().h(bundle, key, value);
            }
        }
    }

    /* JADX INFO: renamed from: k9.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$e", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;D)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Double;", "l", "(Ljava/lang/String;)Ljava/lang/Double;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C0621e extends AbstractC1895y1<Double> {
        C0621e() {
            super(false);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "double";
        }

        @Override // kotlin.AbstractC1895y1
        public /* bridge */ /* synthetic */ void h(Bundle bundle, String str, Double d11) {
            m(bundle, str, d11.doubleValue());
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Double a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            return Double.valueOf(ba.b.h(ba.b.a(bundle), key));
        }

        @Override // kotlin.AbstractC1895y1
        public Double l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return Double.valueOf(Double.parseDouble(value));
        }

        public void m(Bundle bundle, String key, double value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            ba.i.e(ba.i.a(bundle), key, value);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$f", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Float;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Float;", "l", "(Ljava/lang/String;)Ljava/lang/Float;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class f extends AbstractC1895y1<Float> {
        f() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "float_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Float a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return Float.valueOf(ba.b.j(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        public Float l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
                return null;
            }
            return AbstractC1895y1.f25279k.l(value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Float value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            if (value == null) {
                ba.i.m(ba.i.a(bundle), key);
            } else {
                AbstractC1895y1.f25279k.h(bundle, key, value);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$g", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Integer;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Integer;", "l", "(Ljava/lang/String;)Ljava/lang/Integer;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g extends AbstractC1895y1<Integer> {
        g() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "integer_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Integer a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return Integer.valueOf(ba.b.l(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        public Integer l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
                return null;
            }
            return AbstractC1895y1.f25272d.l(value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Integer value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            if (value == null) {
                ba.i.m(ba.i.a(bundle), key);
            } else {
                AbstractC1895y1.f25272d.h(bundle, key, value);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J-\u0010\n\u001a\u00020\t2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u0004\u0018\u00010\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$h", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Long;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Long;", "l", "(Ljava/lang/String;)Ljava/lang/Long;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h extends AbstractC1895y1<Long> {
        h() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "long_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Long a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            return Long.valueOf(ba.b.n(bundleA, key));
        }

        @Override // kotlin.AbstractC1895y1
        public Long l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            if (kotlin.jvm.internal.s.e(value, Address.ADDRESS_NULL_PLACEHOLDER)) {
                return null;
            }
            return AbstractC1895y1.f25276h.l(value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, Long value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            if (value == null) {
                ba.i.m(ba.i.a(bundle), key);
            } else {
                AbstractC1895y1.f25276h.h(bundle, key, value);
            }
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00022\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"k9/e$i", "Le9/y1;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "Ll30/j0;", "m", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "k", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/String;", "l", "(Ljava/lang/String;)Ljava/lang/String;", "n", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class i extends AbstractC1895y1<String> {
        i() {
            super(false);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string_non_nullable";
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public String a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            return (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) ? Address.ADDRESS_NULL_PLACEHOLDER : ba.b.t(bundleA, key);
        }

        @Override // kotlin.AbstractC1895y1
        public String l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return value;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, String value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            kotlin.jvm.internal.s.i(value, "value");
            ba.i.r(ba.i.a(bundle), key, value);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String i(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return C1809b2.c(C1809b2.f25062a, value, null, 2, null);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J5\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u00142\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00172\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"k9/e$j", "Le9/h;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)[Ljava/lang/String;", "o", "(Ljava/lang/String;)[Ljava/lang/String;", "previousValue", "p", "(Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;", "other", "", "s", "([Ljava/lang/String;[Ljava/lang/String;)Z", "", "r", "([Ljava/lang/String;)Ljava/util/List;", "m", "()[Ljava/lang/String;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j extends AbstractC1830h<String[]> {
        j() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "string_nullable[]";
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public String[] k() {
            return new String[0];
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public String[] a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            String[] strArrU = ba.b.u(bundleA, key);
            ArrayList arrayList = new ArrayList(strArrU.length);
            for (String str : strArrU) {
                arrayList.add(AbstractC1895y1.f25285q.l(str));
            }
            return (String[]) arrayList.toArray(new String[0]);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public String[] l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return new String[]{AbstractC1895y1.f25285q.l(value)};
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public String[] g(String value, String[] previousValue) {
            String[] strArr;
            kotlin.jvm.internal.s.i(value, "value");
            return (previousValue == null || (strArr = (String[]) kotlin.collections.n.K(previousValue, l(value))) == null) ? l(value) : strArr;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, String[] value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.i.a(bundle);
            if (value == null) {
                ba.i.m(bundleA, key);
                return;
            }
            ArrayList arrayList = new ArrayList(value.length);
            for (String str : value) {
                if (str == null) {
                    str = Address.ADDRESS_NULL_PLACEHOLDER;
                }
                arrayList.add(str);
            }
            ba.i.s(bundleA, key, (String[]) arrayList.toArray(new String[0]));
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<String> l(String[] value) {
            String strC;
            if (value == null) {
                return u.n();
            }
            ArrayList arrayList = new ArrayList(value.length);
            for (String str : value) {
                if (str == null || (strC = C1809b2.c(C1809b2.f25062a, str, null, 2, null)) == null) {
                    strC = Address.ADDRESS_NULL_PLACEHOLDER;
                }
                arrayList.add(strC);
            }
            return arrayList;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean j(String[] value, String[] other) {
            return kotlin.collections.n.d(value, other);
        }
    }

    /* JADX INFO: compiled from: NavTypeConverter.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001J5\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ.\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00032\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0015\u001a\u00020\u00142\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00022\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"k9/e$k", "Le9/h;", "", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "bundle", "key", "value", "Ll30/j0;", "q", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "n", "(Landroid/os/Bundle;Ljava/lang/String;)Ljava/util/List;", "o", "(Ljava/lang/String;)Ljava/util/List;", "previousValue", "p", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "other", "", "s", "(Ljava/util/List;Ljava/util/List;)Z", "r", "(Ljava/util/List;)Ljava/util/List;", "m", "()Ljava/util/List;", "b", "()Ljava/lang/String;", "name", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class k extends AbstractC1830h<List<? extends String>> {
        k() {
            super(true);
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: b */
        public String getName() {
            return "List<String?>";
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public List<String> k() {
            return u.n();
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public List<String> a(Bundle bundle, String key) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.b.a(bundle);
            if (!ba.b.b(bundleA, key) || ba.b.y(bundleA, key)) {
                return null;
            }
            List listI1 = kotlin.collections.n.i1(ba.b.u(bundleA, key));
            ArrayList arrayList = new ArrayList(u.y(listI1, 10));
            Iterator it = listI1.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC1895y1.f25285q.l((String) it.next()));
            }
            return arrayList;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public List<String> l(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            return u.e(AbstractC1895y1.f25285q.l(value));
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public List<String> g(String value, List<String> previousValue) {
            List<String> listP0;
            kotlin.jvm.internal.s.i(value, "value");
            return (previousValue == null || (listP0 = u.P0(previousValue, l(value))) == null) ? l(value) : listP0;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(Bundle bundle, String key, List<String> value) {
            kotlin.jvm.internal.s.i(bundle, "bundle");
            kotlin.jvm.internal.s.i(key, "key");
            Bundle bundleA = ba.i.a(bundle);
            if (value == null) {
                ba.i.m(bundleA, key);
                return;
            }
            ArrayList arrayList = new ArrayList(u.y(value, 10));
            for (String str : value) {
                if (str == null) {
                    str = Address.ADDRESS_NULL_PLACEHOLDER;
                }
                arrayList.add(str);
            }
            ba.i.s(bundleA, key, (String[]) arrayList.toArray(new String[0]));
        }

        @Override // kotlin.AbstractC1830h
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<String> l(List<String> value) {
            String strC;
            if (value == null) {
                return u.n();
            }
            ArrayList arrayList = new ArrayList(u.y(value, 10));
            for (String str : value) {
                if (str == null || (strC = C1809b2.c(C1809b2.f25062a, str, null, 2, null)) == null) {
                    strC = Address.ADDRESS_NULL_PLACEHOLDER;
                }
                arrayList.add(strC);
            }
            return arrayList;
        }

        @Override // kotlin.AbstractC1895y1
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public boolean j(List<String> value, List<String> other) {
            return kotlin.collections.n.d(value != null ? (String[]) value.toArray(new String[0]) : null, other != null ? (String[]) other.toArray(new String[0]) : null);
        }
    }

    private e() {
    }

    public final AbstractC1895y1<Boolean> a() {
        return BoolNullableType;
    }

    public final AbstractC1895y1<double[]> b() {
        return DoubleArrayType;
    }

    public final AbstractC1895y1<List<Double>> c() {
        return DoubleListType;
    }

    public final AbstractC1895y1<Double> d() {
        return DoubleNullableType;
    }

    public final AbstractC1895y1<Double> e() {
        return DoubleType;
    }

    public final AbstractC1895y1<Float> f() {
        return FloatNullableType;
    }

    public final AbstractC1895y1<Integer> g() {
        return IntNullableType;
    }

    public final AbstractC1895y1<Long> h() {
        return LongNullableType;
    }

    public final AbstractC1895y1<String> i() {
        return StringNonNullableType;
    }

    public final AbstractC1895y1<String[]> j() {
        return StringNullableArrayType;
    }

    public final AbstractC1895y1<List<String>> k() {
        return StringNullableListType;
    }
}
