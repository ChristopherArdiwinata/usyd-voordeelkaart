package kf0;

import com.adyen.threeds2.R;
import java.io.EOFException;
import jf0.d0;
import jf0.j0;
import jf0.r0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0002\b\u0003\u001a7\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u00020\u0002*\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001d\u001a\u00020\f*\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"\u001a\u0010#\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%¨\u0006'"}, d2 = {"Ljf0/j0;", "segment", "", "segmentPos", "", "bytes", "bytesOffset", "bytesLimit", "", "f", "(Ljf0/j0;I[BII)Z", "Ljf0/e;", "", "newline", "", "g", "(Ljf0/e;J)Ljava/lang/String;", "Ljf0/d0;", "options", "selectTruncated", "h", "(Ljf0/e;Ljf0/d0;Z)I", "v", "d", "(J)I", "Ljf0/h;", "fromIndex", "toIndex", "byteCount", "b", "(Ljf0/e;Ljf0/h;JJII)J", "a", "[B", "e", "()[B", "HEX_DIGIT_BYTES", "", "[J", "DigitCountToLargestValue", "okio"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f44506a = r0.a("0123456789abcdef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long[] f44507b = {-1, 9, 99, 999, 9999, 99999, 999999, 9999999, 99999999, 999999999, 9999999999L, 99999999999L, 999999999999L, 9999999999999L, 99999999999999L, 999999999999999L, 9999999999999999L, 99999999999999999L, 999999999999999999L, Long.MAX_VALUE};

    public static final long b(jf0.e eVar, jf0.h bytes, long j11, long j12, int i11, int i12) {
        j0 j0Var;
        int i13;
        long j13 = j11;
        long size = j12;
        kotlin.jvm.internal.s.i(eVar, "<this>");
        kotlin.jvm.internal.s.i(bytes, "bytes");
        long j14 = i12;
        jf0.b.b(bytes.F(), i11, j14);
        if (i12 <= 0) {
            throw new IllegalArgumentException("byteCount == 0");
        }
        long size2 = 0;
        if (j13 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j13).toString());
        }
        if (j13 > size) {
            throw new IllegalArgumentException(("fromIndex > toIndex: " + j13 + " > " + size).toString());
        }
        if (size > eVar.getSize()) {
            size = eVar.getSize();
        }
        long j15 = -1;
        if (j13 == size || (j0Var = eVar.head) == null) {
            return -1L;
        }
        if (eVar.getSize() - j13 >= j13) {
            while (true) {
                long j16 = ((long) (j0Var.limit - j0Var.pos)) + size2;
                if (j16 > j13) {
                    break;
                }
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                size2 = j16;
            }
            byte[] bArrR = bytes.r();
            byte b11 = bArrR[i11];
            long jMin = Math.min(size, (eVar.getSize() - j14) + 1);
            while (size2 < jMin) {
                byte[] bArr = j0Var.data;
                int iMin = (int) Math.min(j0Var.limit, (((long) j0Var.pos) + jMin) - size2);
                i13 = (int) ((((long) j0Var.pos) + j13) - size2);
                while (i13 < iMin) {
                    if (bArr[i13] != b11 || !f(j0Var, i13 + 1, bArrR, i11 + 1, i12)) {
                        i13++;
                    }
                }
                size2 += (long) (j0Var.limit - j0Var.pos);
                j0Var = j0Var.next;
                kotlin.jvm.internal.s.f(j0Var);
                j13 = size2;
            }
            return -1L;
        }
        size2 = eVar.getSize();
        while (size2 > j13) {
            j0Var = j0Var.prev;
            kotlin.jvm.internal.s.f(j0Var);
            size2 -= (long) (j0Var.limit - j0Var.pos);
            j15 = j15;
        }
        long j17 = j15;
        byte[] bArrR2 = bytes.r();
        byte b12 = bArrR2[i11];
        long jMin2 = Math.min(size, (eVar.getSize() - j14) + 1);
        while (size2 < jMin2) {
            byte[] bArr2 = j0Var.data;
            int iMin2 = (int) Math.min(j0Var.limit, (((long) j0Var.pos) + jMin2) - size2);
            i13 = (int) ((((long) j0Var.pos) + j13) - size2);
            while (i13 < iMin2) {
                if (bArr2[i13] != b12 || !f(j0Var, i13 + 1, bArrR2, i11 + 1, i12)) {
                    i13++;
                }
            }
            size2 += (long) (j0Var.limit - j0Var.pos);
            j0Var = j0Var.next;
            kotlin.jvm.internal.s.f(j0Var);
            j13 = size2;
        }
        return j17;
        return ((long) (i13 - j0Var.pos)) + size2;
    }

    public static /* synthetic */ long c(jf0.e eVar, jf0.h hVar, long j11, long j12, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            j12 = Long.MAX_VALUE;
        }
        return b(eVar, hVar, j11, j12, (i13 & 8) != 0 ? 0 : i11, (i13 & 16) != 0 ? hVar.F() : i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(long j11) {
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j11)) * 10) >>> 5;
        return iNumberOfLeadingZeros + (j11 > f44507b[iNumberOfLeadingZeros] ? 1 : 0);
    }

    public static final byte[] e() {
        return f44506a;
    }

    public static final boolean f(j0 segment, int i11, byte[] bytes, int i12, int i13) {
        kotlin.jvm.internal.s.i(segment, "segment");
        kotlin.jvm.internal.s.i(bytes, "bytes");
        int i14 = segment.limit;
        byte[] bArr = segment.data;
        while (i12 < i13) {
            if (i11 == i14) {
                segment = segment.next;
                kotlin.jvm.internal.s.f(segment);
                byte[] bArr2 = segment.data;
                bArr = bArr2;
                i11 = segment.pos;
                i14 = segment.limit;
            }
            if (bArr[i11] != bytes[i12]) {
                return false;
            }
            i11++;
            i12++;
        }
        return true;
    }

    public static final String g(jf0.e eVar, long j11) throws EOFException {
        kotlin.jvm.internal.s.i(eVar, "<this>");
        if (j11 > 0) {
            long j12 = j11 - 1;
            if (eVar.E(j12) == 13) {
                String strN0 = eVar.N0(j12);
                eVar.skip(2L);
                return strN0;
            }
        }
        String strN02 = eVar.N0(j11);
        eVar.skip(1L);
        return strN02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r19 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        return r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int h(jf0.e r17, jf0.d0 r18, boolean r19) {
        /*
            r0 = r17
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.s.i(r0, r1)
            java.lang.String r1 = "options"
            r2 = r18
            kotlin.jvm.internal.s.i(r2, r1)
            jf0.j0 r0 = r0.head
            r1 = -2
            r3 = -1
            if (r0 != 0) goto L18
            if (r19 == 0) goto L17
            return r1
        L17:
            return r3
        L18:
            byte[] r4 = r0.data
            int r5 = r0.pos
            int r6 = r0.limit
            int[] r2 = r2.getTrie()
            r7 = 0
            r9 = r0
            r10 = r3
            r8 = r7
        L26:
            int r11 = r8 + 1
            r12 = r2[r8]
            int r8 = r8 + 2
            r11 = r2[r11]
            if (r11 == r3) goto L31
            r10 = r11
        L31:
            if (r9 != 0) goto L34
            goto L64
        L34:
            r11 = 0
            if (r12 >= 0) goto L7d
            int r12 = r12 * (-1)
            int r13 = r8 + r12
        L3b:
            int r12 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + 1
            r8 = r2[r8]
            if (r5 == r8) goto L48
            goto L87
        L48:
            if (r14 != r13) goto L4c
            r5 = 1
            goto L4d
        L4c:
            r5 = r7
        L4d:
            if (r12 != r6) goto L6d
            kotlin.jvm.internal.s.f(r9)
            jf0.j0 r4 = r9.next
            kotlin.jvm.internal.s.f(r4)
            int r6 = r4.pos
            byte[] r8 = r4.data
            int r9 = r4.limit
            if (r4 != r0) goto L67
            if (r5 == 0) goto L64
            r4 = r8
            r8 = r11
            goto L70
        L64:
            if (r19 == 0) goto L87
            return r1
        L67:
            r16 = r8
            r8 = r4
            r4 = r16
            goto L70
        L6d:
            r8 = r9
            r9 = r6
            r6 = r12
        L70:
            if (r5 == 0) goto L78
            r5 = r2[r14]
            r13 = r6
            r6 = r9
            r9 = r8
            goto La2
        L78:
            r5 = r6
            r6 = r9
            r9 = r8
            r8 = r14
            goto L3b
        L7d:
            int r13 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r14 = r8 + r12
        L85:
            if (r8 != r14) goto L88
        L87:
            return r10
        L88:
            r15 = r2[r8]
            if (r5 != r15) goto La9
            int r8 = r8 + r12
            r5 = r2[r8]
            if (r13 != r6) goto La2
            jf0.j0 r9 = r9.next
            kotlin.jvm.internal.s.f(r9)
            int r4 = r9.pos
            byte[] r6 = r9.data
            int r8 = r9.limit
            r13 = r4
            r4 = r6
            r6 = r8
            if (r9 != r0) goto La2
            r9 = r11
        La2:
            if (r5 < 0) goto La5
            return r5
        La5:
            int r8 = -r5
            r5 = r13
            goto L26
        La9:
            int r8 = r8 + 1
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: kf0.a.h(jf0.e, jf0.d0, boolean):int");
    }

    public static /* synthetic */ int i(jf0.e eVar, d0 d0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return h(eVar, d0Var, z11);
    }
}
