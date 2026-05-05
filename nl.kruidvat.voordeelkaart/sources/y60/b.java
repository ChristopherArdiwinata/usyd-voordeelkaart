package y60;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\b\u0087@\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00012B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0018\u0010\u0012\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001c\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u000b¢\u0006\u0004\b\u001d\u0010\u000fJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u000fJ\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J?\u0010/\u001a\u00020.*\u00060(j\u0002`)2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020%2\u0006\u0010-\u001a\u00020\u000bH\u0002¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020%¢\u0006\u0004\b1\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0010R\u0014\u00104\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0005R\u0014\u00107\u001a\u00020!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00109\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b8\u0010\u0005R\u001a\u0010>\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b<\u0010=\u001a\u0004\b:\u0010;R\u001a\u0010A\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\b@\u0010=\u001a\u0004\b?\u0010;R\u001a\u0010D\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bC\u0010=\u001a\u0004\bB\u0010;R\u001a\u0010G\u001a\u00020\u00068@X\u0081\u0004¢\u0006\f\u0012\u0004\bF\u0010=\u001a\u0004\bE\u0010;R\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bH\u0010\u0005R\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010\u0005R\u0011\u0010M\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bL\u0010\u0005R\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bN\u0010\u0005R\u0011\u0010Q\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bP\u0010\u0005R\u0011\u0010S\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bR\u0010\u0005R\u0011\u0010U\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bT\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006W"}, d2 = {"Ly60/b;", "", "", "rawValue", "o", "(J)J", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "K", "(J)Z", "J", "T", "O", "(JJ)J", "thisMillis", "otherNanos", "j", "(JJJ)J", "scale", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(JI)J", "M", "N", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "n", "(JJ)I", "Ly60/e;", "unit", "R", "(JLy60/e;)J", "", m20.a.f49005b, "(J)Ljava/lang/String;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "whole", "fractional", "fractionalSize", "isoZeroes", "Ll30/j0;", "k", "(JLjava/lang/StringBuilder;IIILjava/lang/String;Z)V", "Q", "a", "F", "value", "E", "(J)Ly60/e;", "storageUnit", "r", "absoluteValue", "s", "(J)I", "getHoursComponent$annotations", "()V", "hoursComponent", "B", "getMinutesComponent$annotations", "minutesComponent", m20.a.f49006c, "getSecondsComponent$annotations", "secondsComponent", "C", "getNanosecondsComponent$annotations", "nanosecondsComponent", "t", "inWholeDays", "u", "inWholeHours", "x", "inWholeMinutes", "z", "inWholeSeconds", "w", "inWholeMilliseconds", "v", "inWholeMicroseconds", "y", "inWholeNanoseconds", "b", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class b implements Comparable<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f90063c = o(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f90064d = d.l(4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f90065e = d.l(-4611686018427387903L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f90066f = o(9223372036854759646L);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long rawValue;

    /* JADX INFO: renamed from: y60.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u00020\u00068\u0006¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010R \u0010\u0016\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u000e\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Ly60/b$a;", "", "<init>", "()V", "", "rawValue", "Ly60/b;", "a", "(J)J", "", "value", "f", "(Ljava/lang/String;)J", "ZERO", "J", "e", "()J", "getZERO-UwyO8pc$annotations", "INFINITE", "b", "NEG_INFINITE", "d", "INVALID", "c", "getINVALID-UwyO8pc$kotlin_stdlib$annotations", "INVALID_RAW_VALUE", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(long rawValue) {
            long jO = b.o(rawValue);
            if (c.a()) {
                if (b.K(jO)) {
                    long jF = b.F(jO);
                    if (-4611686018426999999L <= jF && jF < 4611686018427000000L) {
                        return jO;
                    }
                    throw new AssertionError(b.F(jO) + " ns is out of nanoseconds range");
                }
                long jF2 = b.F(jO);
                if (-4611686018427387903L >= jF2 || jF2 >= 4611686018427387903L) {
                    long jF3 = b.F(jO);
                    if (jF3 != 4611686018427387903L && jF3 != -4611686018427387903L) {
                        throw new AssertionError(b.F(jO) + " ms is out of milliseconds range");
                    }
                }
                long jF4 = b.F(jO);
                if (-4611686018426L > jF4 || jF4 >= 4611686018427L) {
                    return jO;
                }
                throw new AssertionError(b.F(jO) + " ms is denormalized");
            }
            return jO;
        }

        public final long b() {
            return b.f90064d;
        }

        public final long c() {
            return b.f90066f;
        }

        public final long d() {
            return b.f90065e;
        }

        public final long e() {
            return b.f90063c;
        }

        public final long f(String value) {
            kotlin.jvm.internal.s.i(value, "value");
            try {
                long jY = d.y(value, true, false, 4, null);
                if (b.q(jY, b.INSTANCE.c())) {
                    throw new IllegalStateException("invariant failed");
                }
                return jY;
            } catch (IllegalArgumentException e11) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e11);
            }
        }

        private Companion() {
        }
    }

    @l30.e
    private /* synthetic */ b(long j11) {
        this.rawValue = j11;
    }

    public static final int B(long j11) {
        if (L(j11)) {
            return 0;
        }
        return (int) (x(j11) % ((long) 60));
    }

    public static final int C(long j11) {
        if (L(j11)) {
            return 0;
        }
        return (int) (J(j11) ? d.u(F(j11) % ((long) 1000)) : F(j11) % ((long) 1000000000));
    }

    public static final int D(long j11) {
        if (L(j11)) {
            return 0;
        }
        return (int) (z(j11) % ((long) 60));
    }

    private static final e E(long j11) {
        return K(j11) ? e.NANOSECONDS : e.MILLISECONDS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long F(long j11) {
        return j11 >> 1;
    }

    public static int G(long j11) {
        return Long.hashCode(j11);
    }

    public static final boolean H(long j11) {
        return !L(j11);
    }

    private static final boolean J(long j11) {
        return (((int) j11) & 1) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K(long j11) {
        return (((int) j11) & 1) == 0;
    }

    public static final boolean L(long j11) {
        return j11 == f90064d || j11 == f90065e;
    }

    public static final boolean M(long j11) {
        return j11 < 0;
    }

    public static final boolean N(long j11) {
        return j11 > 0;
    }

    public static final long O(long j11, long j12) {
        if ((((int) j11) & 1) != (((int) j12) & 1)) {
            return J(j11) ? j(j11, F(j11), F(j12)) : j(j11, F(j12), F(j11));
        }
        if (K(j11)) {
            return d.o(F(j11) + F(j12));
        }
        long jI = d.i(F(j11), F(j12));
        if (jI != 9223372036854759646L) {
            return (jI == 4611686018427387903L || jI == -4611686018427387903L) ? d.l(jI) : d.m(jI);
        }
        throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
    }

    public static final long P(long j11, int i11) {
        if (L(j11)) {
            if (i11 != 0) {
                return i11 > 0 ? j11 : T(j11);
            }
            throw new IllegalArgumentException("Multiplying infinite duration by zero yields an undefined result.");
        }
        if (i11 == 0) {
            return f90063c;
        }
        long jF = F(j11);
        long j12 = i11;
        long j13 = jF * j12;
        if (!K(j11)) {
            return j13 / j12 == jF ? d.l(f40.k.q(j13, new f40.j(-4611686018427387903L, 4611686018427387903L))) : b40.a.b(jF) * b40.a.a(i11) > 0 ? f90064d : f90065e;
        }
        if (-2147483647L <= jF && jF < 2147483648L) {
            return d.n(j13);
        }
        if (j13 / j12 == jF) {
            return d.o(j13);
        }
        long jV = d.v(jF);
        long j14 = jV * j12;
        long jV2 = d.v((jF - d.u(jV)) * j12) + j14;
        return (j14 / j12 != jV || (jV2 ^ j14) < 0) ? b40.a.b(jF) * b40.a.a(i11) > 0 ? f90064d : f90065e : d.l(f40.k.q(jV2, new f40.j(-4611686018427387903L, 4611686018427387903L)));
    }

    public static final String Q(long j11) {
        StringBuilder sb2 = new StringBuilder();
        if (M(j11)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jR = r(j11);
        long jU = u(jR);
        int iB = B(jR);
        int iD = D(jR);
        int iC = C(jR);
        long j12 = L(j11) ? 9999999999999L : jU;
        boolean z11 = false;
        boolean z12 = j12 != 0;
        boolean z13 = (iD == 0 && iC == 0) ? false : true;
        if (iB != 0 || (z13 && z12)) {
            z11 = true;
        }
        if (z12) {
            sb2.append(j12);
            sb2.append('H');
        }
        if (z11) {
            sb2.append(iB);
            sb2.append('M');
        }
        if (z13 || (!z12 && !z11)) {
            k(j11, sb2, iD, iC, 9, m20.a.f49005b, true);
        }
        return sb2.toString();
    }

    public static final long R(long j11, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        if (j11 == f90064d) {
            return Long.MAX_VALUE;
        }
        if (j11 == f90065e) {
            return Long.MIN_VALUE;
        }
        return f.b(F(j11), E(j11), unit);
    }

    public static String S(long j11) {
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f90064d) {
            return "Infinity";
        }
        if (j11 == f90065e) {
            return "-Infinity";
        }
        boolean zM = M(j11);
        StringBuilder sb2 = new StringBuilder();
        if (zM) {
            sb2.append('-');
        }
        long jR = r(j11);
        long jT = t(jR);
        int iS = s(jR);
        int iB = B(jR);
        int iD = D(jR);
        int iC = C(jR);
        int i11 = 0;
        boolean z11 = jT != 0;
        boolean z12 = iS != 0;
        boolean z13 = iB != 0;
        boolean z14 = (iD == 0 && iC == 0) ? false : true;
        if (z11) {
            sb2.append(jT);
            sb2.append('d');
            i11 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i12 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iS);
            sb2.append('h');
            i11 = i12;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iB);
            sb2.append('m');
            i11 = i13;
        }
        if (z14) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            if (iD != 0 || z11 || z12 || z13) {
                k(j11, sb2, iD, iC, 9, "s", false);
            } else if (iC >= 1000000) {
                k(j11, sb2, iC / 1000000, iC % 1000000, 6, "ms", false);
            } else if (iC >= 1000) {
                k(j11, sb2, iC / 1000, iC % 1000, 3, OTCCPAGeolocationConstants.US, false);
            } else {
                sb2.append(iC);
                sb2.append("ns");
            }
            i11 = i14;
        }
        if (zM && i11 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long T(long j11) {
        return d.k(-F(j11), ((int) j11) & 1);
    }

    private static final long j(long j11, long j12, long j13) {
        long jV = d.v(j13);
        long jI = d.i(j12, jV);
        if (-4611686018426L > jI || jI >= 4611686018427L) {
            return d.l(jI);
        }
        return d.n(d.u(jI) + (j13 - d.u(jV)));
    }

    private static final void k(long j11, StringBuilder sb2, int i11, int i12, int i13, String str, boolean z11) {
        sb2.append(i11);
        if (i12 != 0) {
            sb2.append(com.modiface.mfecommon.utils.h.f20778d);
            String strZ0 = x60.r.z0(String.valueOf(i12), i13, '0');
            int i14 = -1;
            int length = strZ0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i15 = length - 1;
                    if (strZ0.charAt(length) != '0') {
                        i14 = length;
                        break;
                    } else if (i15 < 0) {
                        break;
                    } else {
                        length = i15;
                    }
                }
            }
            int i16 = i14 + 1;
            if (z11 || i16 >= 3) {
                sb2.append((CharSequence) strZ0, 0, ((i14 + 3) / 3) * 3);
                kotlin.jvm.internal.s.h(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strZ0, 0, i16);
                kotlin.jvm.internal.s.h(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ b l(long j11) {
        return new b(j11);
    }

    public static int n(long j11, long j12) {
        long j13 = j11 ^ j12;
        if (j13 < 0 || (((int) j13) & 1) == 0) {
            return kotlin.jvm.internal.s.l(j11, j12);
        }
        int i11 = (((int) j11) & 1) - (((int) j12) & 1);
        return M(j11) ? -i11 : i11;
    }

    public static boolean p(long j11, Object obj) {
        return (obj instanceof b) && j11 == ((b) obj).getRawValue();
    }

    public static final boolean q(long j11, long j12) {
        return j11 == j12;
    }

    public static final long r(long j11) {
        return M(j11) ? T(j11) : j11;
    }

    public static final int s(long j11) {
        if (L(j11)) {
            return 0;
        }
        return (int) (u(j11) % ((long) 24));
    }

    public static final long t(long j11) {
        return R(j11, e.DAYS);
    }

    public static final long u(long j11) {
        return R(j11, e.HOURS);
    }

    public static final long v(long j11) {
        return R(j11, e.MICROSECONDS);
    }

    public static final long w(long j11) {
        return (J(j11) && H(j11)) ? F(j11) : R(j11, e.MILLISECONDS);
    }

    public static final long x(long j11) {
        return R(j11, e.MINUTES);
    }

    public static final long y(long j11) {
        long jF = F(j11);
        if (K(j11)) {
            return jF;
        }
        if (jF > 9223372036854L) {
            return Long.MAX_VALUE;
        }
        if (jF < -9223372036854L) {
            return Long.MIN_VALUE;
        }
        return d.u(jF);
    }

    public static final long z(long j11) {
        return R(j11, e.SECONDS);
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final /* synthetic */ long getRawValue() {
        return this.rawValue;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(b bVar) {
        return m(bVar.getRawValue());
    }

    public boolean equals(Object other) {
        return p(this.rawValue, other);
    }

    public int hashCode() {
        return G(this.rawValue);
    }

    public int m(long j11) {
        return n(this.rawValue, j11);
    }

    public String toString() {
        return S(this.rawValue);
    }

    @l30.e
    public static long o(long j11) {
        return j11;
    }
}
