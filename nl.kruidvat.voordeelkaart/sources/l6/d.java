package l6;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: Constraints.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a7\u0010\u0013\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u0019\u0010\u0015\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u001b\u0010\u001a\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001b\u001a'\u0010 \u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u001f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"", "widthVal", "heightVal", "Ll30/j0;", "k", "(II)V", "size", "", "l", "(I)Ljava/lang/Void;", "minWidth", "maxWidth", "minHeight", "maxHeight", "Ll6/c;", "h", "(IIII)J", "c", "(I)I", "a", "otherConstraints", "e", "(JJ)J", "Ll6/s;", "d", OTUXParamsKeys.OT_UX_WIDTH, "g", "(JI)I", OTUXParamsKeys.OT_UX_HEIGHT, "f", "horizontal", "vertical", "i", "(JII)J", "ui-unit"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {
    public static final long a(int i11, int i12, int i13, int i14) {
        if (!((i13 >= 0) & (i12 >= i11) & (i14 >= i13) & (i11 >= 0))) {
            n.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return h(i11, i12, i13, i14);
    }

    public static /* synthetic */ long b(int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = 0;
        }
        if ((i15 & 2) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        if ((i15 & 4) != 0) {
            i13 = 0;
        }
        if ((i15 & 8) != 0) {
            i14 = Integer.MAX_VALUE;
        }
        return a(i11, i12, i13, i14);
    }

    public static final int c(int i11) {
        if (i11 < 8191) {
            return 13;
        }
        if (i11 < 32767) {
            return 15;
        }
        if (i11 < 65535) {
            return 16;
        }
        return i11 < 262143 ? 18 : 255;
    }

    public static final long d(long j11, long j12) {
        int i11 = (int) (j12 >> 32);
        int iN = c.n(j11);
        int iL = c.l(j11);
        if (i11 < iN) {
            i11 = iN;
        }
        if (i11 <= iL) {
            iL = i11;
        }
        int i12 = (int) (j12 & 4294967295L);
        int iM = c.m(j11);
        int iK = c.k(j11);
        if (i12 < iM) {
            i12 = iM;
        }
        if (i12 <= iK) {
            iK = i12;
        }
        return s.c((((long) iL) << 32) | (((long) iK) & 4294967295L));
    }

    public static final long e(long j11, long j12) {
        int iN = c.n(j11);
        int iL = c.l(j11);
        int iM = c.m(j11);
        int iK = c.k(j11);
        int iN2 = c.n(j12);
        if (iN2 < iN) {
            iN2 = iN;
        }
        if (iN2 > iL) {
            iN2 = iL;
        }
        int iL2 = c.l(j12);
        if (iL2 >= iN) {
            iN = iL2;
        }
        if (iN <= iL) {
            iL = iN;
        }
        int iM2 = c.m(j12);
        if (iM2 < iM) {
            iM2 = iM;
        }
        if (iM2 > iK) {
            iM2 = iK;
        }
        int iK2 = c.k(j12);
        if (iK2 >= iM) {
            iM = iK2;
        }
        if (iM <= iK) {
            iK = iM;
        }
        return a(iN2, iL, iM2, iK);
    }

    public static final int f(long j11, int i11) {
        int iM = c.m(j11);
        int iK = c.k(j11);
        if (i11 < iM) {
            i11 = iM;
        }
        return i11 > iK ? iK : i11;
    }

    public static final int g(long j11, int i11) {
        int iN = c.n(j11);
        int iL = c.l(j11);
        if (i11 < iN) {
            i11 = iN;
        }
        return i11 > iL ? iL : i11;
    }

    public static final long h(int i11, int i12, int i13, int i14) {
        int i15 = i14 == Integer.MAX_VALUE ? i13 : i14;
        int iC = c(i15);
        int i16 = i12 == Integer.MAX_VALUE ? i11 : i12;
        int iC2 = c(i16);
        if (iC + iC2 > 31) {
            k(i16, i15);
        }
        int i17 = i12 + 1;
        int i18 = i14 + 1;
        int i19 = iC2 - 13;
        return c.b((((long) (i17 & (~(i17 >> 31)))) << 33) | ((long) ((i19 >> 1) + (i19 & 1))) | (((long) i11) << 2) | (((long) i13) << (iC2 + 2)) | (((long) (i18 & (~(i18 >> 31)))) << (iC2 + 33)));
    }

    public static final long i(long j11, int i11, int i12) {
        int iN = c.n(j11) + i11;
        if (iN < 0) {
            iN = 0;
        }
        int iL = c.l(j11);
        if (iL != Integer.MAX_VALUE && (iL = iL + i11) < 0) {
            iL = 0;
        }
        int iM = c.m(j11) + i12;
        if (iM < 0) {
            iM = 0;
        }
        int iK = c.k(j11);
        return a(iN, iL, iM, (iK == Integer.MAX_VALUE || (iK = iK + i12) >= 0) ? iK : 0);
    }

    public static /* synthetic */ long j(long j11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        return i(j11, i11, i12);
    }

    public static final void k(int i11, int i12) {
        throw new IllegalArgumentException("Can't represent a width of " + i11 + " and height of " + i12 + " in Constraints");
    }

    public static final Void l(int i11) {
        throw new IllegalArgumentException("Can't represent a size of " + i11 + " in Constraints");
    }
}
