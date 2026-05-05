package t2;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RowColumnMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lt2/n3;", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "Ll5/x0;", "measureScope", "", "Ll5/u0;", "measurables", "", "Ll5/s1;", "placeables", "startIndex", "endIndex", "", "crossAxisOffset", "currentLineIndex", "Ll5/w0;", "a", "(Lt2/n3;IIIIILl5/x0;Ljava/util/List;[Ll5/s1;II[II)Ll5/w0;", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o3 {
    public static final InterfaceC2458w0 a(n3 n3Var, int i11, int i12, int i13, int i14, int i15, InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, AbstractC2444s1[] abstractC2444s1Arr, int i16, int i17, int[] iArr, int i18) {
        int i19;
        char c11;
        char c12;
        int i21;
        int iMax;
        int iMax2;
        n3 n3Var2;
        int i22;
        long j11;
        int i23;
        int i24 = i14;
        long j12 = i15;
        int i25 = i17 - i16;
        int[] iArr2 = new int[i25];
        int i26 = 0;
        int i27 = i16;
        int i28 = 0;
        int i29 = 0;
        int i31 = 0;
        int i32 = 0;
        int i33 = 0;
        float f11 = 0.0f;
        while (true) {
            int i34 = 1;
            if (i27 >= i17) {
                break;
            }
            InterfaceC2451u0 interfaceC2451u0 = list.get(i27);
            RowColumnParentData rowColumnParentDataC = m3.c(interfaceC2451u0);
            float fE = m3.e(rowColumnParentDataC);
            if (i31 == 0 && !m3.f(rowColumnParentDataC)) {
                i34 = i26;
            }
            if (fE > 0.0f) {
                f11 += fE;
                i32++;
                i22 = i27;
                j11 = j12;
            } else {
                if (i24 != Integer.MAX_VALUE && rowColumnParentDataC != null) {
                    rowColumnParentDataC.c();
                }
                int i35 = i13 - i33;
                AbstractC2444s1 abstractC2444s1N0 = abstractC2444s1Arr[i27];
                if (abstractC2444s1N0 == null) {
                    int i36 = i13 != Integer.MAX_VALUE ? i35 < 0 ? i26 : i35 : Integer.MAX_VALUE;
                    i22 = i27;
                    n3Var2 = n3Var;
                    j11 = j12;
                    i23 = i29;
                    abstractC2444s1N0 = interfaceC2451u0.n0(n3.m(n3Var2, 0, 0, i36, i24, false, 16, null));
                } else {
                    n3Var2 = n3Var;
                    i22 = i27;
                    j11 = j12;
                    i23 = i29;
                }
                int iH = n3Var2.h(abstractC2444s1N0);
                int iB = n3Var2.b(abstractC2444s1N0);
                iArr2[i22 - i16] = iH;
                int i37 = i35 - iH;
                if (i37 < 0) {
                    i37 = 0;
                }
                int iMin = Math.min(i15, i37);
                i33 += iH + iMin;
                int iMax3 = Math.max(i23, iB);
                abstractC2444s1Arr[i22] = abstractC2444s1N0;
                i29 = iMax3;
                i28 = iMin;
            }
            i27 = i22 + 1;
            i31 = i34;
            j12 = j11;
            i26 = 0;
        }
        n3 n3Var3 = n3Var;
        long j13 = j12;
        int i38 = i29;
        if (i32 == 0) {
            i33 -= i28;
            i19 = 0;
        } else {
            long j14 = j13 * ((long) (i32 - 1));
            long jRound = ((long) ((i13 != Integer.MAX_VALUE ? i13 : i11) - i33)) - j14;
            if (jRound < 0) {
                jRound = 0;
            }
            float f12 = jRound / f11;
            for (int i39 = i16; i39 < i17; i39++) {
                jRound -= (long) Math.round(m3.e(m3.c(list.get(i39))) * f12);
            }
            int i41 = i16;
            int i42 = 0;
            while (i41 < i17) {
                if (abstractC2444s1Arr[i41] == null) {
                    InterfaceC2451u0 interfaceC2451u02 = list.get(i41);
                    RowColumnParentData rowColumnParentDataC2 = m3.c(interfaceC2451u02);
                    float fE2 = m3.e(rowColumnParentDataC2);
                    if (i24 != Integer.MAX_VALUE && rowColumnParentDataC2 != null) {
                        rowColumnParentDataC2.c();
                    }
                    if (!(fE2 > 0.0f)) {
                        u2.a.b("All weights <= 0 should have placeables");
                    }
                    int iB2 = b40.a.b(jRound);
                    long j15 = jRound - ((long) iB2);
                    int iMax4 = Math.max(0, Math.round(fE2 * f12) + iB2);
                    if (m3.b(rowColumnParentDataC2)) {
                        c11 = 65535;
                        if (iMax4 != Integer.MAX_VALUE) {
                            c12 = 65535;
                            i21 = iMax4;
                        }
                        n3Var3 = n3Var;
                        AbstractC2444s1 abstractC2444s1N02 = interfaceC2451u02.n0(n3Var3.c(i21, 0, iMax4, i24, true));
                        int iH2 = n3Var3.h(abstractC2444s1N02);
                        int iB3 = n3Var3.b(abstractC2444s1N02);
                        iArr2[i41 - i16] = iH2;
                        i42 += iH2;
                        int iMax5 = Math.max(i38, iB3);
                        abstractC2444s1Arr[i41] = abstractC2444s1N02;
                        i38 = iMax5;
                        jRound = j15;
                    } else {
                        c11 = 65535;
                    }
                    c12 = c11;
                    i21 = 0;
                    n3Var3 = n3Var;
                    AbstractC2444s1 abstractC2444s1N022 = interfaceC2451u02.n0(n3Var3.c(i21, 0, iMax4, i24, true));
                    int iH22 = n3Var3.h(abstractC2444s1N022);
                    int iB32 = n3Var3.b(abstractC2444s1N022);
                    iArr2[i41 - i16] = iH22;
                    i42 += iH22;
                    int iMax52 = Math.max(i38, iB32);
                    abstractC2444s1Arr[i41] = abstractC2444s1N022;
                    i38 = iMax52;
                    jRound = j15;
                }
                i41++;
                i24 = i14;
            }
            i19 = (int) (((long) i42) + j14);
            int i43 = i13 - i33;
            if (i19 < 0) {
                i19 = 0;
            }
            if (i19 > i43) {
                i19 = i43;
            }
        }
        int i44 = i38;
        if (i31 != 0) {
            iMax = 0;
            iMax2 = 0;
            for (int i45 = i16; i45 < i17; i45++) {
                AbstractC2444s1 abstractC2444s1 = abstractC2444s1Arr[i45];
                kotlin.jvm.internal.s.f(abstractC2444s1);
                n0 n0VarA = m3.a(m3.d(abstractC2444s1));
                Integer numB = n0VarA != null ? n0VarA.b(abstractC2444s1) : null;
                if (numB != null) {
                    int iIntValue = numB.intValue();
                    int iB4 = n3Var3.b(abstractC2444s1);
                    iMax = Math.max(iMax, iIntValue != Integer.MIN_VALUE ? numB.intValue() : 0);
                    if (iIntValue == Integer.MIN_VALUE) {
                        iIntValue = iB4;
                    }
                    iMax2 = Math.max(iMax2, iB4 - iIntValue);
                }
            }
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        int i46 = i33 + i19;
        if (i46 < 0) {
            i46 = 0;
        }
        int iMax6 = Math.max(i46, i11);
        int iMax7 = Math.max(i44, Math.max(i12, iMax2 + iMax));
        int[] iArr3 = new int[i25];
        n3Var3.g(iMax6, iArr2, iArr3, interfaceC2461x0);
        return n3Var3.k(abstractC2444s1Arr, interfaceC2461x0, iMax, iArr3, iMax6, iMax7, iArr, i18, i16, i17);
    }
}
