package f40;

import f40.e;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Ranges.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000f\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0002*\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\r\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0014\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\r\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\r\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001a\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u000f\u001a\u0019\u0010\u001b\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u0012\u001a\u0019\u0010\u001c\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0015\u001a\u0019\u0010\u001d\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u0018\u001a5\u0010 \u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u00028\u00000\u001e*\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u00002\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010!\u001a!\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a!\u0010$\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\r\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\r\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'\u001a!\u0010(\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\r\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)\u001a1\u0010,\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u00028\u00000\u001e*\u00028\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0007¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010/\u001a\u00020\u0000*\u00020\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000.¢\u0006\u0004\b/\u00100\u001a\u001f\u00101\u001a\u00020\u0010*\u00020\u00102\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100.¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"", "to", "Lf40/e;", "t", "(II)Lf40/e;", "u", "(Lf40/e;)Lf40/e;", "step", "v", "(Lf40/e;I)Lf40/e;", "Lf40/g;", "w", "(II)Lf40/g;", "minimumValue", "f", "(II)I", "", "g", "(JJ)J", "", "e", "(FF)F", "", "d", "(DD)D", "maximumValue", "j", "k", "i", "h", "", "T", "s", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "n", "(III)I", "p", "(JJJ)J", "m", "(FFF)F", "l", "(DDD)D", "Lf40/c;", "range", "r", "(Ljava/lang/Comparable;Lf40/c;)Ljava/lang/Comparable;", "Lf40/d;", "o", "(ILf40/d;)I", "q", "(JLf40/d;)J", "kotlin-stdlib"}, k = 5, mv = {2, 3, 0}, xi = 49, xs = "kotlin/ranges/RangesKt")
public class m extends l {
    public static double d(double d11, double d12) {
        return d11 < d12 ? d12 : d11;
    }

    public static float e(float f11, float f12) {
        return f11 < f12 ? f12 : f11;
    }

    public static int f(int i11, int i12) {
        return i11 < i12 ? i12 : i11;
    }

    public static long g(long j11, long j12) {
        return j11 < j12 ? j12 : j11;
    }

    public static double h(double d11, double d12) {
        return d11 > d12 ? d12 : d11;
    }

    public static float i(float f11, float f12) {
        return f11 > f12 ? f12 : f11;
    }

    public static int j(int i11, int i12) {
        return i11 > i12 ? i12 : i11;
    }

    public static long k(long j11, long j12) {
        return j11 > j12 ? j12 : j11;
    }

    public static double l(double d11, double d12, double d13) {
        if (d12 <= d13) {
            return d11 < d12 ? d12 : d11 > d13 ? d13 : d11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d13 + " is less than minimum " + d12 + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static float m(float f11, float f12, float f13) {
        if (f12 <= f13) {
            return f11 < f12 ? f12 : f11 > f13 ? f13 : f11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f13 + " is less than minimum " + f12 + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static int n(int i11, int i12, int i13) {
        if (i12 <= i13) {
            return i11 < i12 ? i12 : i11 > i13 ? i13 : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i13 + " is less than minimum " + i12 + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static int o(int i11, d<Integer> range) {
        s.i(range, "range");
        if (range instanceof c) {
            return ((Number) r(Integer.valueOf(i11), (c) range)).intValue();
        }
        if (!range.isEmpty()) {
            return i11 < ((Number) range.getStart()).intValue() ? ((Number) range.getStart()).intValue() : i11 > ((Number) range.d()).intValue() ? ((Number) range.d()).intValue() : i11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static long p(long j11, long j12, long j13) {
        if (j12 <= j13) {
            return j11 < j12 ? j12 : j11 > j13 ? j13 : j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j13 + " is less than minimum " + j12 + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static long q(long j11, d<Long> range) {
        s.i(range, "range");
        if (range instanceof c) {
            return ((Number) r(Long.valueOf(j11), (c) range)).longValue();
        }
        if (!range.isEmpty()) {
            return j11 < ((Number) range.getStart()).longValue() ? ((Number) range.getStart()).longValue() : j11 > ((Number) range.d()).longValue() ? ((Number) range.d()).longValue() : j11;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static <T extends Comparable<? super T>> T r(T t11, c<T> range) {
        s.i(t11, "<this>");
        s.i(range, "range");
        if (!range.isEmpty()) {
            return (!range.b(t11, range.getStart()) || range.b(range.getStart(), t11)) ? (!range.b(range.d(), t11) || range.b(t11, range.d())) ? t11 : range.d() : range.getStart();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + com.modiface.mfecommon.utils.h.f20778d);
    }

    public static <T extends Comparable<? super T>> T s(T t11, T t12, T t13) {
        s.i(t11, "<this>");
        if (t12 == null || t13 == null) {
            if (t12 != null && t11.compareTo(t12) < 0) {
                return t12;
            }
            if (t13 != null && t11.compareTo(t13) > 0) {
                return t13;
            }
        } else {
            if (t12.compareTo(t13) > 0) {
                throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t13 + " is less than minimum " + t12 + com.modiface.mfecommon.utils.h.f20778d);
            }
            if (t11.compareTo(t12) < 0) {
                return t12;
            }
            if (t11.compareTo(t13) > 0) {
                return t13;
            }
        }
        return t11;
    }

    public static e t(int i11, int i12) {
        return e.INSTANCE.a(i11, i12, -1);
    }

    public static e u(e eVar) {
        s.i(eVar, "<this>");
        return e.INSTANCE.a(eVar.getLast(), eVar.getFirst(), -eVar.getStep());
    }

    public static e v(e eVar, int i11) {
        s.i(eVar, "<this>");
        l.a(i11 > 0, Integer.valueOf(i11));
        e.Companion companion = e.INSTANCE;
        int first = eVar.getFirst();
        int last = eVar.getLast();
        if (eVar.getStep() <= 0) {
            i11 = -i11;
        }
        return companion.a(first, last, i11);
    }

    public static g w(int i11, int i12) {
        return i12 <= Integer.MIN_VALUE ? g.INSTANCE.a() : new g(i11, i12 - 1);
    }
}
