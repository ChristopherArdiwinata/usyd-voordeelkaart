package q50;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BinaryVersion.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0969a f62466f = new C0969a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f62467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f62468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f62469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f62470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Integer> f62471e;

    /* JADX INFO: renamed from: q50.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinaryVersion.kt */
    public static final class C0969a {
        public /* synthetic */ C0969a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0969a() {
        }
    }

    public a(int... numbers) {
        List<Integer> listN;
        s.i(numbers, "numbers");
        this.f62467a = numbers;
        Integer numS0 = n.s0(numbers, 0);
        this.f62468b = numS0 != null ? numS0.intValue() : -1;
        Integer numS02 = n.s0(numbers, 1);
        this.f62469c = numS02 != null ? numS02.intValue() : -1;
        Integer numS03 = n.s0(numbers, 2);
        this.f62470d = numS03 != null ? numS03.intValue() : -1;
        if (numbers.length <= 3) {
            listN = u.n();
        } else {
            if (numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + numbers.length + com.modiface.mfecommon.utils.h.f20778d);
            }
            listN = u.k1(n.e(numbers).subList(3, numbers.length));
        }
        this.f62471e = listN;
    }

    public final int a() {
        return this.f62468b;
    }

    public final int b() {
        return this.f62469c;
    }

    public final boolean c(int i11, int i12, int i13) {
        int i14 = this.f62468b;
        if (i14 > i11) {
            return true;
        }
        if (i14 < i11) {
            return false;
        }
        int i15 = this.f62469c;
        if (i15 > i12) {
            return true;
        }
        return i15 >= i12 && this.f62470d >= i13;
    }

    public final boolean d(a version) {
        s.i(version, "version");
        return c(version.f62468b, version.f62469c, version.f62470d);
    }

    public final boolean e(int i11, int i12, int i13) {
        int i14 = this.f62468b;
        if (i14 < i11) {
            return true;
        }
        if (i14 > i11) {
            return false;
        }
        int i15 = this.f62469c;
        if (i15 < i12) {
            return true;
        }
        return i15 <= i12 && this.f62470d <= i13;
    }

    public boolean equals(Object obj) {
        if (obj == null || !s.e(getClass(), obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f62468b == aVar.f62468b && this.f62469c == aVar.f62469c && this.f62470d == aVar.f62470d && s.e(this.f62471e, aVar.f62471e);
    }

    protected final boolean f(a ourVersion) {
        s.i(ourVersion, "ourVersion");
        int i11 = this.f62468b;
        return i11 == 0 ? ourVersion.f62468b == 0 && this.f62469c == ourVersion.f62469c : i11 == ourVersion.f62468b && this.f62469c <= ourVersion.f62469c;
    }

    public final int[] g() {
        return this.f62467a;
    }

    public int hashCode() {
        int i11 = this.f62468b;
        int i12 = i11 + (i11 * 31) + this.f62469c;
        int i13 = i12 + (i12 * 31) + this.f62470d;
        return i13 + (i13 * 31) + this.f62471e.hashCode();
    }

    public String toString() {
        int[] iArrG = g();
        ArrayList arrayList = new ArrayList();
        for (int i11 : iArrG) {
            if (i11 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList.isEmpty() ? "unknown" : u.C0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}
