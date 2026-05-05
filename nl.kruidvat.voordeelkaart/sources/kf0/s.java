package kf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import jf0.f0;
import jf0.q0;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.n0;
import l30.z;

/* JADX INFO: compiled from: ZipFiles.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001f\u001a\u00020\u001d*\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010!\u001a\u00020\u001d*\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001b\u0010$\u001a\u00020\u0005*\u00020\u00102\u0006\u0010#\u001a\u00020\u0005H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010&\u001a\u0004\u0018\u00010\u0005*\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010%\u001a\u0017\u0010(\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001cH\u0000¢\u0006\u0004\b(\u0010)\u001a!\u0010,\u001a\u0004\u0018\u00010\u001c2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0000¢\u0006\u0004\b,\u0010-\"\u0018\u00101\u001a\u00020.*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Ljf0/f0;", "zipPath", "Ljf0/k;", "fileSystem", "Lkotlin/Function1;", "Lkf0/n;", "", "predicate", "Ljf0/q0;", "i", "(Ljf0/f0;Ljf0/k;Lz30/l;)Ljf0/q0;", "", "entries", "", "e", "(Ljava/util/List;)Ljava/util/Map;", "Ljf0/g;", "l", "(Ljf0/g;)Lkf0/n;", "Lkf0/h;", "o", "(Ljf0/g;)Lkf0/h;", "regularRecord", "t", "(Ljf0/g;Lkf0/h;)Lkf0/h;", "", "extraSize", "Lkotlin/Function2;", "", "Ll30/j0;", "block", "p", "(Ljf0/g;ILz30/p;)V", "u", "(Ljf0/g;)V", "centralDirectoryZipEntry", "q", "(Ljf0/g;Lkf0/n;)Lkf0/n;", "r", "filetime", "g", "(J)J", "date", "time", "f", "(II)Ljava/lang/Long;", "", "h", "(I)Ljava/lang/String;", "hex", "okio"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class s {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((n) t11).getCanonicalPath(), ((n) t12).getCanonicalPath());
        }
    }

    private static final Map<f0, n> e(List<n> list) {
        f0 f0VarE = f0.Companion.e(f0.INSTANCE, "/", false, 1, null);
        Map<f0, n> mapM = r0.m(z.a(f0VarE, new n(f0VarE, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (n nVar : kotlin.collections.u.Y0(list, new a())) {
            if (mapM.put(nVar.getCanonicalPath(), nVar) == null) {
                while (true) {
                    f0 f0VarK = nVar.getCanonicalPath().k();
                    if (f0VarK != null) {
                        n nVar2 = mapM.get(f0VarK);
                        if (nVar2 != null) {
                            nVar2.c().add(nVar.getCanonicalPath());
                            break;
                        }
                        n nVar3 = new n(f0VarK, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                        mapM.put(f0VarK, nVar3);
                        nVar3.c().add(nVar.getCanonicalPath());
                        nVar = nVar3;
                    }
                }
            }
        }
        return mapM;
    }

    public static final Long f(int i11, int i12) {
        if (i12 == -1) {
            return null;
        }
        return Long.valueOf(u.a(((i11 >> 9) & 127) + 1980, (i11 >> 5) & 15, i11 & 31, (i12 >> 11) & 31, (i12 >> 5) & 63, (i12 & 31) << 1));
    }

    public static final long g(long j11) {
        return (j11 / ((long) 10000)) - 11644473600000L;
    }

    private static final String h(int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0x");
        String string = Integer.toString(i11, x60.a.a(16));
        kotlin.jvm.internal.s.h(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00de A[Catch: all -> 0x00df, TRY_ENTER, TryCatch #13 {all -> 0x00df, blocks: (B:13:0x0062, B:15:0x006b, B:18:0x007c, B:43:0x00de, B:46:0x00e2, B:47:0x00e9, B:48:0x00ea), top: B:139:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010b A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:3:0x0019, B:5:0x0027, B:6:0x0030, B:10:0x004e, B:12:0x005a, B:65:0x010b, B:59:0x00ff, B:66:0x010c, B:93:0x016e, B:97:0x017f, B:90:0x0168, B:100:0x0182, B:103:0x018e, B:104:0x0195, B:105:0x0196, B:106:0x0199, B:107:0x019a, B:108:0x01b4, B:7:0x0038, B:9:0x0041, B:67:0x011d, B:70:0x0125, B:72:0x0135, B:74:0x0141, B:77:0x0148, B:78:0x014c, B:79:0x0153, B:80:0x0154, B:87:0x0161, B:56:0x00f8), top: B:118:0x0019, inners: #0, #2, #3, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final jf0.q0 i(jf0.f0 r18, jf0.k r19, z30.l<? super kf0.n, java.lang.Boolean> r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kf0.s.i(jf0.f0, jf0.k, z30.l):jf0.q0");
    }

    public static /* synthetic */ q0 j(f0 f0Var, jf0.k kVar, z30.l lVar, int i11, Object obj) throws IOException {
        if ((i11 & 4) != 0) {
            lVar = new z30.l() { // from class: kf0.r
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(s.k((n) obj2));
                }
            };
        }
        return i(f0Var, kVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(n it) {
        kotlin.jvm.internal.s.i(it, "it");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final n l(final jf0.g gVar) throws IOException {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        int iX1 = gVar.x1();
        if (iX1 != 33639248) {
            throw new IOException("bad zip: expected " + h(33639248) + " but was " + h(iX1));
        }
        gVar.skip(4L);
        short sB0 = gVar.B0();
        int i11 = sB0 & 65535;
        if ((sB0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + h(i11));
        }
        int iB0 = gVar.B0() & 65535;
        int iB02 = gVar.B0() & 65535;
        int iB03 = gVar.B0() & 65535;
        long jX1 = ((long) gVar.x1()) & 4294967295L;
        final m0 m0Var = new m0();
        m0Var.f45122a = ((long) gVar.x1()) & 4294967295L;
        final m0 m0Var2 = new m0();
        m0Var2.f45122a = ((long) gVar.x1()) & 4294967295L;
        int iB04 = gVar.B0() & 65535;
        int iB05 = gVar.B0() & 65535;
        int iB06 = gVar.B0() & 65535;
        gVar.skip(8L);
        final m0 m0Var3 = new m0();
        m0Var3.f45122a = ((long) gVar.x1()) & 4294967295L;
        String strN0 = gVar.N0(iB04);
        if (x60.r.a0(strN0, (char) 0, false, 2, null)) {
            throw new IOException("bad zip: filename contains 0x00");
        }
        long j11 = m0Var2.f45122a == 4294967295L ? 8 : 0L;
        if (m0Var.f45122a == 4294967295L) {
            j11 += (long) 8;
        }
        if (m0Var3.f45122a == 4294967295L) {
            j11 += (long) 8;
        }
        final long j12 = j11;
        final n0 n0Var = new n0();
        final n0 n0Var2 = new n0();
        final n0 n0Var3 = new n0();
        final j0 j0Var = new j0();
        p(gVar, iB05, new z30.p() { // from class: kf0.p
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return s.m(j0Var, j12, m0Var2, gVar, m0Var, m0Var3, n0Var, n0Var2, n0Var3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        if (j12 <= 0 || j0Var.f45117a) {
            return new n(f0.Companion.e(f0.INSTANCE, "/", false, 1, null).m(strN0), x60.r.G(strN0, "/", false, 2, null), gVar.N0(iB06), jX1, m0Var.f45122a, m0Var2.f45122a, iB0, m0Var3.f45122a, iB03, iB02, (Long) n0Var.f45123a, (Long) n0Var2.f45123a, (Long) n0Var3.f45123a, null, null, null, 57344, null);
        }
        throw new IOException("bad zip: zip64 extra required but absent");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 m(j0 j0Var, long j11, m0 m0Var, final jf0.g gVar, m0 m0Var2, m0 m0Var3, final n0 n0Var, final n0 n0Var2, final n0 n0Var3, int i11, long j12) throws IOException {
        if (i11 != 1) {
            if (i11 == 10) {
                if (j12 < 4) {
                    throw new IOException("bad zip: NTFS extra too short");
                }
                gVar.skip(4L);
                p(gVar, (int) (j12 - 4), new z30.p() { // from class: kf0.q
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return s.n(n0Var, gVar, n0Var2, n0Var3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                    }
                });
            }
        } else {
            if (j0Var.f45117a) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            j0Var.f45117a = true;
            if (j12 < j11) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            long jE0 = m0Var.f45122a;
            if (jE0 == 4294967295L) {
                jE0 = gVar.E0();
            }
            m0Var.f45122a = jE0;
            m0Var2.f45122a = m0Var2.f45122a == 4294967295L ? gVar.E0() : 0L;
            m0Var3.f45122a = m0Var3.f45122a == 4294967295L ? gVar.E0() : 0L;
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r2v6, types: [T, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Long] */
    public static final l30.j0 n(n0 n0Var, jf0.g gVar, n0 n0Var2, n0 n0Var3, int i11, long j11) throws IOException {
        if (i11 == 1) {
            if (n0Var.f45123a != 0) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
            if (j11 != 24) {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
            }
            n0Var.f45123a = Long.valueOf(gVar.E0());
            n0Var2.f45123a = Long.valueOf(gVar.E0());
            n0Var3.f45123a = Long.valueOf(gVar.E0());
        }
        return l30.j0.f45804a;
    }

    private static final h o(jf0.g gVar) throws IOException {
        int iB0 = gVar.B0() & 65535;
        int iB02 = gVar.B0() & 65535;
        long jB0 = gVar.B0() & 65535;
        if (jB0 != (gVar.B0() & 65535) || iB0 != 0 || iB02 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        gVar.skip(4L);
        return new h(jB0, 4294967295L & ((long) gVar.x1()), gVar.B0() & 65535);
    }

    private static final void p(jf0.g gVar, int i11, z30.p<? super Integer, ? super Long, l30.j0> pVar) throws IOException {
        long j11 = i11;
        while (j11 != 0) {
            if (j11 < 4) {
                throw new IOException("bad zip: truncated header in extra field");
            }
            int iB0 = gVar.B0() & 65535;
            long jB0 = ((long) gVar.B0()) & 65535;
            long j12 = j11 - ((long) 4);
            if (j12 < jB0) {
                throw new IOException("bad zip: truncated value in extra field");
            }
            gVar.K0(jB0);
            long size = gVar.getBufferField().getSize();
            pVar.invoke(Integer.valueOf(iB0), Long.valueOf(jB0));
            long size2 = (gVar.getBufferField().getSize() + jB0) - size;
            if (size2 < 0) {
                throw new IOException("unsupported zip: too many bytes processed for " + iB0);
            }
            if (size2 > 0) {
                gVar.getBufferField().skip(size2);
            }
            j11 = j12 - jB0;
        }
    }

    public static final n q(jf0.g gVar, n centralDirectoryZipEntry) throws IOException {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        kotlin.jvm.internal.s.i(centralDirectoryZipEntry, "centralDirectoryZipEntry");
        n nVarR = r(gVar, centralDirectoryZipEntry);
        kotlin.jvm.internal.s.f(nVarR);
        return nVarR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final n r(final jf0.g gVar, n nVar) throws IOException {
        int iX1 = gVar.x1();
        if (iX1 != 67324752) {
            throw new IOException("bad zip: expected " + h(67324752) + " but was " + h(iX1));
        }
        gVar.skip(2L);
        short sB0 = gVar.B0();
        int i11 = sB0 & 65535;
        if ((sB0 & 1) != 0) {
            throw new IOException("unsupported zip: general purpose bit flag=" + h(i11));
        }
        gVar.skip(18L);
        long jB0 = ((long) gVar.B0()) & 65535;
        int iB0 = gVar.B0() & 65535;
        gVar.skip(jB0);
        if (nVar == null) {
            gVar.skip(iB0);
            return null;
        }
        final n0 n0Var = new n0();
        final n0 n0Var2 = new n0();
        final n0 n0Var3 = new n0();
        p(gVar, iB0, new z30.p() { // from class: kf0.o
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return s.s(gVar, n0Var, n0Var2, n0Var3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
            }
        });
        return nVar.a((Integer) n0Var.f45123a, (Integer) n0Var2.f45123a, (Integer) n0Var3.f45123a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r10v2, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r13v6, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Integer] */
    public static final l30.j0 s(jf0.g gVar, n0 n0Var, n0 n0Var2, n0 n0Var3, int i11, long j11) throws IOException {
        if (i11 == 21589) {
            if (j11 < 1) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            byte b11 = gVar.readByte();
            boolean z11 = (b11 & 1) == 1;
            boolean z12 = (b11 & 2) == 2;
            boolean z13 = (b11 & 4) == 4;
            long j12 = z11 ? 5L : 1L;
            if (z12) {
                j12 += 4;
            }
            if (z13) {
                j12 += 4;
            }
            if (j11 < j12) {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
            if (z11) {
                n0Var.f45123a = Integer.valueOf(gVar.x1());
            }
            if (z12) {
                n0Var2.f45123a = Integer.valueOf(gVar.x1());
            }
            if (z13) {
                n0Var3.f45123a = Integer.valueOf(gVar.x1());
            }
        }
        return l30.j0.f45804a;
    }

    private static final h t(jf0.g gVar, h hVar) throws IOException {
        gVar.skip(12L);
        int iX1 = gVar.x1();
        int iX12 = gVar.x1();
        long jE0 = gVar.E0();
        if (jE0 != gVar.E0() || iX1 != 0 || iX12 != 0) {
            throw new IOException("unsupported zip: spanned");
        }
        gVar.skip(8L);
        return new h(jE0, gVar.E0(), hVar.getCommentByteCount());
    }

    public static final void u(jf0.g gVar) throws IOException {
        kotlin.jvm.internal.s.i(gVar, "<this>");
        r(gVar, null);
    }
}
