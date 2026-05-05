package y60;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: Duration.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u0017\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010\u001d\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001b\u0010\u001f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001f\u0010\b\u001a\u001d\u0010!\u001a\u0004\u0018\u00010\u0001*\u00020\f2\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u0004\u0018\u00010\u0001*\u00020\f2\u0006\u0010 \u001a\u00020\u0000H\u0002¢\u0006\u0004\b#\u0010\"\u001a\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010&\u001a\u0017\u0010*\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010&\u001a\u0017\u0010,\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010&\u001a\u001f\u0010/\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0000H\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00101\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010&\u001a\u0017\u00102\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u0010&\"\u001e\u00107\u001a\u00020\t*\u00020\u00018BX\u0082\u0004¢\u0006\f\u0012\u0004\b5\u00106\u001a\u0004\b3\u00104\"\u0018\u0010:\u001a\u00020\u0006*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109\"\u0018\u0010=\u001a\u00020\u0000*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006>"}, d2 = {"", "Ly60/e;", "unit", "Ly60/b;", "C", "(ILy60/e;)J", "", m20.a.f49006c, "(JLy60/e;)J", "", "B", "(DLy60/e;)J", "", "value", "", "strictIso", "throwException", "x", "(Ljava/lang/String;ZZ)J", "startIndex", "A", "(Ljava/lang/String;IZ)J", "hasSign", "w", "(Ljava/lang/String;IZZ)J", "other", "i", "(JJ)J", "endIndex", "z", "(Ljava/lang/String;IILy60/e;)J", "p", "start", "j", "(Ljava/lang/String;I)Ly60/e;", "t", "nanos", "v", "(J)J", "millis", "u", "normalNanos", "n", "normalMillis", "l", "normalValue", "unitDiscriminator", "k", "(JI)J", "o", "m", "r", "(Ly60/e;)D", "getFractionMultiplier$annotations", "(Ly60/e;)V", "fractionMultiplier", "q", "(Ly60/e;)J", "fallbackFractionMultiplier", "s", "(Ly60/e;)I", "shortNameLength", "kotlin-stdlib"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: compiled from: Duration.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f90070a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.MICROSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.NANOSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f90070a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013a  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:42:0x008b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final long A(java.lang.String r22, int r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y60.d.A(java.lang.String, int, boolean):long");
    }

    public static final long B(double d11, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        double dA = f.a(d11, unit, e.NANOSECONDS);
        if (Double.isNaN(dA)) {
            throw new IllegalArgumentException("Duration value cannot be NaN.");
        }
        long jF = b40.a.f(dA);
        return (-4611686018426999999L > jF || jF >= 4611686018427000000L) ? m(b40.a.f(f.a(d11, unit, e.MILLISECONDS))) : n(jF);
    }

    public static final long C(int i11, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        return unit.compareTo(e.SECONDS) <= 0 ? n(f.c(i11, unit, e.NANOSECONDS)) : D(i11, unit);
    }

    public static final long D(long j11, e unit) {
        kotlin.jvm.internal.s.i(unit, "unit");
        e eVar = e.NANOSECONDS;
        long jC = f.c(4611686018426999999L, eVar, unit);
        if ((-jC) <= j11 && j11 <= jC) {
            return n(f.c(j11, unit, eVar));
        }
        e eVar2 = e.MILLISECONDS;
        return unit.compareTo(eVar2) >= 0 ? l(((long) b40.a.b(j11)) * g.d(Math.abs(f40.k.g(j11, -9223372036854775807L)), unit)) : l(f40.k.p(f.b(j11, unit, eVar2), -4611686018427387903L, 4611686018427387903L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long i(long j11, long j12) {
        if (j11 != 4611686018427387903L && j11 != -4611686018427387903L) {
            return (j12 == 4611686018427387903L || j12 == -4611686018427387903L) ? j12 : f40.k.p(j11 + j12, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j12 || j12 >= 4611686018427387903L) && (j12 ^ j11) < 0) {
            return 9223372036854759646L;
        }
        return j11;
    }

    private static final e j(String str, int i11) {
        char cCharAt = str.charAt(i11);
        char cCharAt2 = i11 < x60.r.i0(str) ? str.charAt(i11 + 1) : (char) 0;
        if (cCharAt == 'd') {
            return e.DAYS;
        }
        if (cCharAt == 'h') {
            return e.HOURS;
        }
        if (cCharAt == 's') {
            return e.SECONDS;
        }
        if (cCharAt == 'u') {
            if (cCharAt2 == 's') {
                return e.MICROSECONDS;
            }
            return null;
        }
        if (cCharAt == 'm') {
            return cCharAt2 == 's' ? e.MILLISECONDS : e.MINUTES;
        }
        if (cCharAt == 'n' && cCharAt2 == 's') {
            return e.NANOSECONDS;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long k(long j11, int i11) {
        return b.INSTANCE.a((j11 << 1) + ((long) i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long l(long j11) {
        return b.INSTANCE.a((j11 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(long j11) {
        return (-4611686018426L > j11 || j11 >= 4611686018427L) ? l(f40.k.p(j11, -4611686018427387903L, 4611686018427387903L)) : n(u(j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long n(long j11) {
        return b.INSTANCE.a(j11 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long o(long j11) {
        return (-4611686018426999999L > j11 || j11 >= 4611686018427000000L) ? l(v(j11)) : n(j11);
    }

    private static final long p(long j11, e eVar) {
        return b40.a.f(j11 * r(eVar));
    }

    private static final long q(e eVar) {
        int i11 = a.f90070a[eVar.ordinal()];
        if (i11 == 5) {
            return 60000000000L;
        }
        if (i11 == 6) {
            return 3600000000000L;
        }
        if (i11 == 7) {
            return 86400000000000L;
        }
        throw new IllegalStateException(("Invalid unit: " + eVar + " for fallback fraction multiplier").toString());
    }

    private static final double r(e eVar) {
        switch (a.f90070a[eVar.ordinal()]) {
            case 1:
                return 1.0E-12d;
            case 2:
                return 1.0E-15d;
            case 3:
                return 1.0E-9d;
            case 4:
                return 1.0E-6d;
            case 5:
                return 6.0E-5d;
            case 6:
                return 0.0036d;
            case 7:
                return 0.0864d;
            default:
                throw new IllegalStateException(("Unknown unit: " + eVar).toString());
        }
    }

    private static final int s(e eVar) {
        int i11 = a.f90070a[eVar.ordinal()];
        return (i11 == 1 || i11 == 2 || i11 == 3) ? 2 : 1;
    }

    private static final e t(String str, int i11) {
        char cCharAt = str.charAt(i11);
        if (cCharAt == 'D') {
            return e.DAYS;
        }
        if (cCharAt == 'H') {
            return e.HOURS;
        }
        if (cCharAt == 'M') {
            return e.MINUTES;
        }
        if (cCharAt != 'S') {
            return null;
        }
        return e.SECONDS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long u(long j11) {
        return j11 * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long v(long j11) {
        return j11 / ((long) 1000000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x018e, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0191, code lost:
    
        if (r10 == r4) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0193, code lost:
    
        if (r10 != r1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0196, code lost:
    
        r2 = (((long) r14) * ((long) 1000000000)) + ((long) r12);
        r4 = r13;
        r13 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01a1, code lost:
    
        if (r28 != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a9, code lost:
    
        return y60.b.INSTANCE.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01af, code lost:
    
        throw new java.lang.IllegalArgumentException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01b0, code lost:
    
        r22 = r2;
        r4 = -1;
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01b6, code lost:
    
        r10 = j(r25, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ba, code lost:
    
        if (r10 != null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01bc, code lost:
    
        r0 = "Unknown duration unit short name: " + r25.charAt(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d1, code lost:
    
        if (r28 != false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d9, code lost:
    
        return y60.b.INSTANCE.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01df, code lost:
    
        throw new java.lang.IllegalArgumentException(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01e0, code lost:
    
        if (r7 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01e6, code lost:
    
        if (r7.compareTo(r10) > 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01e8, code lost:
    
        if (r28 != false) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01f0, code lost:
    
        return y60.b.INSTANCE.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01f8, code lost:
    
        throw new java.lang.IllegalArgumentException("Unexpected order of duration components");
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01f9, code lost:
    
        r7 = y60.d.a.f90070a[r10.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0203, code lost:
    
        if (r7 == 1) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0206, code lost:
    
        if (r7 == 2) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0208, code lost:
    
        r8 = i(r8, y60.g.d(r5, r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0212, code lost:
    
        r14 = 1000000;
        r8 = r8 + (r5 / r14);
        r5 = r19 + (r5 % r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x021d, code lost:
    
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0220, code lost:
    
        r8 = r8 + (r5 / 1000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x022d, code lost:
    
        if (r8 > 4611686018426L) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x022f, code lost:
    
        r5 = (r5 % 1000) * 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0232, code lost:
    
        r5 = s(r10) + r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0237, code lost:
    
        if (r22 == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0239, code lost:
    
        if (r5 >= r1) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x023b, code lost:
    
        if (r28 != false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0243, code lost:
    
        return y60.b.INSTANCE.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x024b, code lost:
    
        throw new java.lang.IllegalArgumentException("Fractional component must be last");
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0252, code lost:
    
        if (r10.compareTo(y60.e.MINUTES) < 0) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0258, code lost:
    
        if ((r5 - r4) <= 15) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x025a, code lost:
    
        r2 = z(r25, r4, r5 - s(r10), r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0265, code lost:
    
        r2 = p(r2, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0269, code lost:
    
        r7 = r10;
        r4 = r18;
        r12 = false;
        r10 = r19 + r2;
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0273, code lost:
    
        r2 = r5;
        r7 = r10;
        r4 = r18;
        r10 = r19;
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x027c, code lost:
    
        if (r28 != false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0284, code lost:
    
        return y60.b.INSTANCE.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x028a, code lost:
    
        throw new java.lang.IllegalArgumentException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f0, code lost:
    
        r19 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f2, code lost:
    
        if (r13 == r2) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f4, code lost:
    
        if (r13 == r1) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fc, code lost:
    
        if (r25.charAt(r13) != '.') goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fe, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0101, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0102, code lost:
    
        if (r2 == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0104, code lost:
    
        r4 = r13 + 1;
        r10 = y60.h.f90072a;
        r10 = java.lang.Math.min(r13 + 7, r25.length());
        r11 = r4;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0114, code lost:
    
        if (r11 >= r10) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0116, code lost:
    
        r12 = r25.charAt(r11);
        r22 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011e, code lost:
    
        if ('0' > r12) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0120, code lost:
    
        if (r12 >= ':') goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0122, code lost:
    
        r14 = ((r14 << 3) + (r14 << 1)) + (r12 - '0');
        r11 = r11 + 1;
        r2 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0130, code lost:
    
        r22 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0132, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0137, code lost:
    
        if (r10 >= (6 - (r11 - r4))) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0139, code lost:
    
        r14 = (r14 << 1) + (r14 << 3);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0141, code lost:
    
        r2 = java.lang.Math.min(r11 + 9, r25.length());
        r10 = r11;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x014d, code lost:
    
        if (r10 >= r2) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x014f, code lost:
    
        r23 = r2;
        r2 = r25.charAt(r10);
        r24 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0159, code lost:
    
        if ('0' > r2) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x015b, code lost:
    
        if (r2 >= ':') goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x015d, code lost:
    
        r12 = ((r12 << 3) + (r12 << 1)) + (r2 - '0');
        r10 = r24 + 1;
        r2 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016b, code lost:
    
        r24 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x016d, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0172, code lost:
    
        if (r10 >= (9 - (r24 - r11))) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0174, code lost:
    
        r12 = (r12 << 1) + (r12 << 3);
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017c, code lost:
    
        r10 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0182, code lost:
    
        if (r10 >= r25.length()) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0184, code lost:
    
        r2 = r25.charAt(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018a, code lost:
    
        if ('0' > r2) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018c, code lost:
    
        if (r2 >= ':') goto L199;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final long w(java.lang.String r25, int r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instruction units count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y60.d.w(java.lang.String, int, boolean, boolean):long");
    }

    private static final long x(String str, boolean z11, boolean z12) {
        int i11;
        int i12;
        long jB;
        if (str.length() == 0) {
            if (z12) {
                throw new IllegalArgumentException("The string is empty");
            }
            return b.INSTANCE.c();
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '+') {
            i11 = cCharAt != '-' ? 0 : 1;
            i12 = i11;
        } else {
            i11 = 0;
            i12 = 1;
        }
        boolean z13 = i12 > 0;
        if (str.length() <= i12) {
            if (z12) {
                throw new IllegalArgumentException("No components");
            }
            return b.INSTANCE.c();
        }
        if (str.charAt(i12) == 'P') {
            jB = A(str, i12 + 1, z12);
        } else {
            if (z11) {
                if (z12) {
                    throw new IllegalArgumentException("");
                }
                return b.INSTANCE.c();
            }
            jB = x60.r.J(str, i12, "Infinity", 0, Math.max(str.length() - i12, 8), true) ? b.INSTANCE.b() : w(str, i12, z13, z12);
        }
        return (i11 == 0 || b.q(jB, b.INSTANCE.c())) ? jB : b.T(jB);
    }

    static /* synthetic */ long y(String str, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        return x(str, z11, z12);
    }

    private static final long z(String str, int i11, int i12, e eVar) {
        kotlin.jvm.internal.s.g(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(i11, i12);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return b40.a.f(Double.parseDouble(strSubstring) * q(eVar));
    }
}
